import React, { useEffect, useState, useContext } from 'react';
import { FormGroup, Label, Input } from 'reactstrap';
import { getCurrentUser } from '../api/calls';
import { updateUserInfo } from '../api/calls';
import ChangePasswordModal from "../components/ChangePasswordModal.jsx";
import { AuthContext } from "../contexts/AuthProvider.jsx";
import { useNavigate } from "react-router-dom";

export default function Account() {
  const [user, setUser] = useState(null);
  const [isEditing, setIsEditing] = useState(false);
  const [name, setName] = useState(""); 
  const [email, setEmail] = useState("");
  const [age, setAge] = useState("");
  const [sex, setSex] = useState("");
  const [race, setRace] = useState("");

  const [isModalOpen, setModalOpen] = useState(false);
  const toggleModal = () => setModalOpen(!isModalOpen);
  const navigate = useNavigate();

  const {signOut, isAuthenticated, authLoading} = useContext(AuthContext);

  useEffect(() => {
    if (!isAuthenticated && !authLoading) {
        navigate("/signIn");
    }
  }, [isAuthenticated, navigate, authLoading]);
  
  async function handleLogout() {
        await signOut(); 
        navigate("/"); 
    }

  useEffect(() => {
    async function getUser() {
      try {
        const userData = await getCurrentUser();
        setUser(userData);
        console.log("Current User:", userData);
      } catch (err) {
        console.log("Error getting user:", err);
      }
    }
    getUser();
  }, []);

  useEffect(() => {
    if (user && user.userInfo) {
    setName(user.userInfo?.name);
    setEmail(user.userInfo?.email);
    setAge(user.userInfo?.age);
    setSex(user.userInfo?.sex);
    setRace(user.userInfo?.race);
    }
  }, [user]);

  function handleUnlock() {
    setIsEditing(true);
  }

    function handleCancel() { 
    setIsEditing(false);
    setName(user.userInfo?.name);
    setEmail(user.userInfo?.email);
    setAge(user.userInfo?.age);
    setSex(user.userInfo?.sex);
    setRace(user.userInfo?.race);
  }

  async function handleSaveChanges(e) {
    e.preventDefault();
    const newUserInfo = {
      name: name,
      email: email,
      age: age,
      sex: sex,
      race: race,
    };

    try {
      const response = await updateUserInfo(newUserInfo);
      setIsEditing(false);
      console.log("Changes successful:", response);
      alert("Info updated successfully!");
    } catch (error) {
      console.error("Changes failed:", error);
      alert("Changes failed");
    }
    }

  return (
    <div className="myContainerCart" >
    <div className="myContainer" >
      <div className="div" style={{ maxWidth: '800px', margin: '0 auto', paddingBottom:'20px' }}>
    
      {user ? (
        <div className="user-info-container" style={{ marginTop: '75px', textAlign: 'left' }}>
          <h3 className ="display-6"> <strong>Account Details</strong></h3>
          <div className="mb-3">
          <label className="lead"><strong>User ID:</strong> {user.id}</label><br />
        </div>

        <div className="div">

          <div className="mb-3">
            <label className="lead"><strong>Name:</strong></label><br />
            <input
              type="text"
              name="name"
              value={name}
              onChange={(e) => setName(e.target.value)}
              readOnly = {!isEditing}
              style={{ width: '300px' }}
            />
          </div>

          <div className="mb-3">
            <label className="lead"><strong>Email:</strong></label><br />
            <input
              type="email"
              name="email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
              readOnly = {!isEditing}
              style={{ width: '300px' }}
            />
          </div>

          <div className="mb-3">
            <label className="lead"><strong>Age:</strong></label><br />
            <input
              type="number"
              name="age"
              value={age}
              onChange={(e) => setAge(e.target.value)}
              readOnly = {!isEditing}
              style={{ width: '150px' }}
            />
          </div>

          <FormGroup style={{ marginTop: '15px' }}>
            <Label for="sexSelect"><span className="lead"><strong>Sex</strong></span></Label>
            <Input
              id="sexSelect"
              name="sex"
              type="select"
              value={sex}
              disabled = {!isEditing}
              onChange={(e) => setSex(e.target.value)}
            >
              <option value="">{sex}</option>
              <option>Male</option>
              <option>Female</option>
              <option>Prefer not to say</option>
            </Input>
          </FormGroup>
        
          <FormGroup style={{ marginTop: '15px' }}>
            <Label for="sexSelect"><span className="lead"><strong>Race</strong></span></Label>
            <Input
              id="sexSelect"
              name="sex"
              type="select"
              value={race}
              disabled = {!isEditing}
              onChange={(e) => setRace(e.target.value)}
            >
              <option value="">{race}</option>
              <option>White</option>
              <option>Black</option>
              <option>Hispanic</option>
              <option>Asian</option>
              <option>American Indian</option>
              <option>Other</option>
              <option>Prefer not to say</option>
            </Input>
          </FormGroup>

          {!isEditing && (
            <div className="div" style={{
            display: 'flex',
            gap: '15px',
            }}>
              <button
                type="submit"
                className="button"
                style={{
                    backgroundColor: '#7CC248',
                    color: '#383b40',
                    padding: '10px 20px',
                    border: 'none',
                    cursor: 'pointer',
                }}
                onClick={handleUnlock}>
                  Edit Info
                </button>

                <button style={{
                  border: "1px solid #ccc"}}
                  onClick={toggleModal}>
                  Change Password
                </button>
                <ChangePasswordModal
                  isOpen={isModalOpen}
                  toggle={toggleModal}
                  userId={user.id}
                />
            </div>
          )}

          {isEditing && (
            <div className="div" style={{
            display: 'flex',
            gap: '15px',
            }}>
              <button
                type="submit"
                className="button"
                style={{
                    backgroundColor: '#7CC248',
                    color: '#383b40',
                    padding: '10px 20px',
                    border: 'none',
                    cursor: 'pointer',
                }}
                onClick={handleSaveChanges}>
                  Save Changes
              </button>

              <button
                type="submit"
                className="button"
                style={{
                    backgroundColor: '#da3630ff',
                    color: '#ffff',
                    padding: '10px 20px',
                    border: 'none',
                    cursor: 'pointer',
                }}
                onClick={handleCancel}>
                  Cancel
              </button>
            </div>
          )}

        </div>

          <hr />
          <div className="div" style={{
            display: 'flex',
            justifyContent: 'flex-end',
            width: '100%'        
            }}>
              <button
                type="submit"
                className="button"
                style={{
                    backgroundColor: '#da3630ff',
                    color: '#ffff',
                    padding: '10px 20px',
                    border: 'none',
                    cursor: 'pointer',
                }}
                onClick={handleLogout}>
                  Logout
              </button>
              </div>

          <h4 className ="display-6"> <strong>Orders</strong></h4>
          <div style={{ maxHeight: '500px', overflowY: 'auto' }}>
          {user.orders?.length > 0  ? (
            <ul style={{ paddingLeft: '20px', listStyleType: 'none' }}>
              {user.orders.map((order) => (
                <li
                  key={order.orderNumber}
                  style={{
                    marginBottom: '15px',
                    padding: '10px',
                    border: '1px solid #ccc',
                    borderRadius: '8px',
                    backgroundColor: '#f9f9f9'
                  }}
                >
                  <span className="lead"><strong>Order Number:</strong> {order.orderNumber}</span><br></br>
                  <span className="lead"><strong>Date:</strong> {order.orderDate}</span><br></br>
                  <span className="lead"><strong>Total:</strong> ${order.orderTotal}</span><br></br>
                  <span className="lead"><strong>Status:</strong> {order.orderStatus}</span><br></br>

                  <div className="div" style={{ marginTop: '15px'}}>
                    <span className="lead" ><strong>Items Purchased:</strong></span><br></br>
                  </div>
                  
                  {<ul style={{ paddingLeft: '20px' }}>
                      {order.cart.map((item) => (
                        <li key={item.id} style={{ marginBottom: '5px' }}>
                            {item.product.name} — Qty: {item.quantity}
                        </li>
                      ))}
                    </ul>}
                </li>
              ))}
            </ul>
          ) : ( <p>No orders yet.</p>)}
          </div>
        </div>
      ) : ( <p>Loading user data...</p>)}
    </div>
    </div>
    </div>
  );
}
