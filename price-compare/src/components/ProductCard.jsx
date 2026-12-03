import { Link } from "react-router-dom";

export default function ProductCard({ p }) {
  return (
    <Link to={`/product/${p.id}`} className="card">
      <img src={p.image} alt={p.title} />
      <div className="card-body">
        <div className="title">{p.title}</div>
        <div className="price">From ₹{p.lowestPrice.toLocaleString("en-IN")}</div>
        <div className="muted">Available on {p.storeCount} stores</div>
      </div>
    </Link>
  );
}