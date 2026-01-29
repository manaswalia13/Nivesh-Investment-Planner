import React, { useState, useRef } from 'react';
import axios from 'axios';
import { PieChart, Pie, Cell, Tooltip, Legend, ResponsiveContainer, AreaChart, Area, XAxis, YAxis, CartesianGrid } from 'recharts';
import jsPDF from 'jspdf';
import html2canvas from 'html2canvas';
import './App.css';

function App() {
  // --- STATE MANAGEMENT ---
  const [formData, setFormData] = useState({
    savingsAmount: '',
    timePeriodYears: '',
    riskAppetite: 'Medium',
    investmentType: 'SIP' // Default to Monthly Investment
  });
  
  const [plan, setPlan] = useState(null);
  
  // Reference for the PDF Download area
  const resultRef = useRef();

  // --- HANDLERS ---
  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const response = await axios.post('http://localhost:8080/api/nivesh/calculate', {
        savingsAmount: Number(formData.savingsAmount),
        timePeriodYears: Number(formData.timePeriodYears),
        riskAppetite: formData.riskAppetite,
        investmentType: formData.investmentType
      });
      setPlan(response.data);
    } catch (error) {
      console.error("Error connecting to backend", error);
      alert("Error: Could not connect to Backend. Ensure Java app is running on Port 8080.");
    }
  };

  // --- PDF GENERATION ---
  const handleDownloadPDF = async () => {
    if (!resultRef.current) return;
    
    const element = resultRef.current;
    const canvas = await html2canvas(element, { scale: 2 }); // Scale 2 for better quality
    const data = canvas.toDataURL('image/png');
    
    const pdf = new jsPDF('p', 'mm', 'a4');
    const imgProperties = pdf.getImageProperties(data);
    const pdfWidth = pdf.internal.pageSize.getWidth();
    const pdfHeight = (imgProperties.height * pdfWidth) / imgProperties.width;
    
    pdf.text("Nivesh Investment Report", 10, 10);
    pdf.addImage(data, 'PNG', 0, 20, pdfWidth, pdfHeight);
    pdf.save('My_Investment_Plan.pdf');
  };

  const COLORS = ['#0088FE', '#00C49F', '#FFBB28', '#FF8042'];

  return (
    <div className="container">
      <div className="header">
        <h1>Nivesh 📈</h1>
        <p>Smart Wealth Advisor</p>
      </div>

      <div className="main-content">
        
        {/* --- INPUT FORM --- */}
        <div className="form-card">
          <h2>Create Strategy</h2>
          <form onSubmit={handleSubmit}>
            
            <div className="input-group">
              <label>Investment Mode</label>
              <select name="investmentType" value={formData.investmentType} onChange={handleChange}>
                <option value="SIP">Monthly (SIP)</option>
                <option value="LumpSum">One-Time (Lump Sum)</option>
              </select>
            </div>

            <div className="input-group">
              <label>{formData.investmentType === 'SIP' ? 'Monthly Investment (₹)' : 'Total Amount (₹)'}</label>
              <input 
                type="number" 
                name="savingsAmount" 
                value={formData.savingsAmount} 
                onChange={handleChange} 
                placeholder="e.g. 5000"
                required 
              />
            </div>

            <div className="input-group">
              <label>Duration (Years)</label>
              <input 
                type="number" 
                name="timePeriodYears" 
                value={formData.timePeriodYears} 
                onChange={handleChange} 
                placeholder="e.g. 10"
                required 
              />
            </div>

            <div className="input-group">
              <label>Risk Appetite</label>
              <select name="riskAppetite" value={formData.riskAppetite} onChange={handleChange}>
                <option value="Low">Low (Safe)</option>
                <option value="Medium">Medium (Balanced)</option>
                <option value="High">High (Aggressive)</option>
              </select>
            </div>

            <button type="submit">Analyze Market & Plan</button>
          </form>
        </div>

        {/* --- RESULTS SECTION --- */}
        {plan && (
          <div className="results-wrapper">
             {/* The ref is here so we only capture the report part */}
            <div className="results-card" ref={resultRef}> 
              <div className="result-header">
                  <h2>Your Financial Blueprint</h2>
                  <span className="badge">{plan.marketSentiment || "Market Neutral"}</span>
              </div>

              {/* Summary Numbers */}
              <div className="stats-grid">
                <div className="stat-box">
                  <h3>Projected Wealth</h3>
                  <p>₹ {plan.totalMaturityValue.toLocaleString()}</p>
                </div>
                <div className="stat-box">
                  <h3>Est. Returns</h3>
                  <p style={{color: '#27ae60'}}>+ ₹ {plan.totalProjectedReturn.toLocaleString()}</p>
                </div>
              </div>

              {/* AI Recommendations */}
              <div className="recommendation-box">
                  <h3>🚀 Top Picks for You</h3>
                  <ul>
                      {plan.recommendedAssets && plan.recommendedAssets.map((asset, index) => (
                          <li key={index}>{asset}</li>
                      ))}
                  </ul>
              </div>

              {/* Charts */}
              <div className="charts-row">
                <div className="chart-box">
                   <h4>Allocation</h4>
                   <ResponsiveContainer width="100%" height={200}>
                      <PieChart>
                        <Pie
                          data={Object.keys(plan.allocationMap).map(key => ({ name: key, value: plan.allocationMap[key] }))}
                          cx="50%" cy="50%" outerRadius={60} fill="#8884d8" dataKey="value"
                        >
                          {Object.keys(plan.allocationMap).map((entry, index) => (
                            <Cell key={`cell-${index}`} fill={COLORS[index % COLORS.length]} />
                          ))}
                        </Pie>
                        <Tooltip />
                      </PieChart>
                   </ResponsiveContainer>
                </div>

                <div className="chart-box">
                   <h4>Growth Trajectory</h4>
                   <ResponsiveContainer width="100%" height={200}>
                      <AreaChart data={plan.growthGraph}>
                        <CartesianGrid strokeDasharray="3 3" />
                        <XAxis dataKey="year" hide />
                        <YAxis hide />
                        <Tooltip formatter={(value) => `₹${value.toLocaleString()}`} />
                        <Area type="monotone" dataKey="value" stroke="#8884d8" fill="#8884d8" />
                      </AreaChart>
                   </ResponsiveContainer>
                </div>
              </div>
            </div>

            {/* Download Button (Outside the PDF capture area) */}
            <button className="btn-download" onClick={handleDownloadPDF}>
                ⬇ Download PDF Report
            </button>
          </div>
        )}
      </div>
    </div>
  );
}

export default App;