import React, { useEffect, useState } from 'react';
import { getAllProducts } from '../api/calls';
import { Carousel } from 'react-bootstrap';
import FilterModal from "../components/FilterModal.jsx";
import searchIcon from "../assets/action_icons/search.svg"
import filterIcon from "../assets/action_icons/filter.svg"
import { useCart } from '../contexts/CartContext';

export default function ShopDashboard() {
  const { cart, addToCart } = useCart();
  const [products, setProducts] = useState([]);
  const [searchTerm, setSearchTerm] = useState('')
  const [searchProducts, setSearchProducts] = useState([]);
  const [filterTerms, setFilterTerms] = useState([]);
  const [isModalOpen, setModalOpen] = useState(false);
  const toggleModal = () => setModalOpen(!isModalOpen);

  function  handleApplyFilters(selectedCategories)  {
  setFilterTerms(selectedCategories);
  toggleModal();

};

  useEffect(() => {
    async function loadProducts() {
        const productData = await getAllProducts();
        setProducts(productData);
    }
    loadProducts();
  }, []);

  useEffect(() => {
    let results = products;
    
    if(searchTerm){
      results = results.filter(item => 
        item.name.toLowerCase().includes(searchTerm.toLowerCase()) ||
        item.description.toLowerCase().includes(searchTerm.toLowerCase())
      );

    }
    if (filterTerms.length > 0) {
      results = results.filter(item =>
        filterTerms.includes(item.category)
    );
  } 
  setSearchProducts(results);

  }, [searchTerm, products, filterTerms]);

  return (
    <div className="myContainerCart">
    <div className="myContainer">
      <h1 className="display-1 animated-heading">Welcome to the shopping page!</h1>
      <div style={{ width: "500px", margin: "10px auto", display: "flex", gap: "5px" }}>
        <input 
        className ="form-control"
        type="text"
        placeholder="Search..."
        value={searchTerm}
        onChange={(e) => setSearchTerm(e.target.value)}
      /> 
      <button style={{
        border: "1px solid #ccc"}}
        onClick={toggleModal}>
        <img src={filterIcon} alt="Filter" width="24" height="24" />
      </button>
      <FilterModal
        isOpen={isModalOpen}
        toggle={toggleModal}
        onApply={handleApplyFilters}
      />
       
      </div>

      <ul style={{ listStyle: "none", padding: 10 }}>
        {searchProducts.map((p) => (
        <li key={p.id} style={{ marginBottom: "30px" }}>
            <h3 className="display-5">{p.name} – ${p.price}</h3>
            <span className="lead">{p.description}</span>
            <div style={{ display: "flex", flexWrap: "wrap", gap: "10px" }}>
            {p.images && p.images.length > 0 ? (
            <div style={{ width: "300px", margin: "10px auto" }}>
                <Carousel variant="dark">
                {p.images.map((img) => (
                    <Carousel.Item key={img.id}>
                    <img
                        className="d-block w-100"
                        src={`data:image/png;base64,${img.imageData}`}
                        alt={p.name}
                        style={{ height: "200px", objectFit: "cover", borderRadius: "8px" }}
                    />
                    </Carousel.Item>
                ))}
                </Carousel>
            </div>
    ) : (<p style={{textAlign: "center"}}>No images available</p>)}
    </div>
        <button
            type="submit"
            className="button"
            style={{
            backgroundColor: '#7BC248',
            color: '#383b40',
            padding: '10px 20px',
            border: 'none',  
            cursor: 'pointer',
            }}
            onClick={() => {addToCart(p); 
            alert("Item added to cart");
            }}>
            <span className="lead">Add to cart</span>
        </button>
        </li>
        ))}
      </ul>
    </div>
    </div>
  );
}
