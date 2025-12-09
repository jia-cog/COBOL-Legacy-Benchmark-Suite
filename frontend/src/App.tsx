import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { MenuPage } from './pages';
import './App.css';

/**
 * App component - main application entry point
 * Sets up React Router for navigation between menu options
 * 
 * Routes align with the COBOL system's menu structure:
 * - / : Main menu (MENMAP)
 * - /portfolio : Portfolio Position Inquiry (future: INQPORT)
 * - /history : Transaction History (future: INQHIST)
 */
const App: React.FC = () => {
  return (
    <Router>
      <div className="App">
        <Routes>
          {/* Main Menu Route */}
          <Route path="/" element={<MenuPage />} />
          
          {/* Portfolio Position Inquiry - placeholder for future implementation */}
          <Route 
            path="/portfolio" 
            element={
              <div style={{ padding: '2rem', textAlign: 'center' }}>
                <h1>Portfolio Position Inquiry</h1>
                <p>This feature will be implemented in a future ticket.</p>
                <p>Maps to COBOL program: INQPORT.cbl</p>
              </div>
            } 
          />
          
          {/* Transaction History - placeholder for future implementation */}
          <Route 
            path="/history" 
            element={
              <div style={{ padding: '2rem', textAlign: 'center' }}>
                <h1>Transaction History</h1>
                <p>This feature will be implemented in a future ticket.</p>
                <p>Maps to COBOL program: INQHIST.cbl</p>
              </div>
            } 
          />
          
          {/* Catch-all redirect to main menu */}
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </div>
    </Router>
  );
};

export default App;
