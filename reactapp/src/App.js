import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import PetListing from "./components/PetListing";
import PetDetails from "./components/PetDetails";

function App() {
  return (
    <Router>
      <Routes>
        <Route path="/" element={<PetListing />} />
        <Route path="/pets/:id" element={<PetDetails />} />
        <Route path="*" element={<div>Page Not Found</div>} />
      </Routes>
    </Router>
  );
}

export default App;