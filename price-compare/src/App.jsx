import { Routes, Route, Link } from "react-router-dom";
import Home from "./pages/Home";
import Results from "./pages/Results";
import Compare from "./pages/Compare";

export default function App() {
  return (
    <div className="app">
      <header className="header">
        <Link to="/">PriceCompare</Link>
      </header>
      <main className="main">
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/search" element={<Results />} />
          <Route path="/product/:id" element={<Compare />} />
        </Routes>
      </main>
    </div>
  );
}