
import React, { useState } from "react";
import { updatePassword } from '../api/calls';
import {
  Modal,
  ModalHeader,
  ModalBody,
  ModalFooter,
  Button,
} from "reactstrap";

export default function ChangePasswordModal({ isOpen, toggle, userId }) {

  const [currentPass, setCurrentPass] = useState("");
  const [newPass, setNewPass] = useState("");
  const [confirmPass, setConfirmPass] = useState("");

  async function handleApply() { 
    if(newPass != confirmPass){
        alert("Passwords don't match");
    }
    else{
        const newPasswordInfo = {
            id: userId,
            currentPassword: currentPass,
            newPassword: newPass
            };

        try {
            const response = await updatePassword(newPasswordInfo);
            console.log("Changes successful:", response);
            toggle();
            alert("Password updated successfully!");
        } catch (error) {
            console.error(error);
            alert(error.message);
        }
    }
    
  };

  return (
    <Modal isOpen={isOpen} toggle={toggle} centered>
      <ModalHeader toggle={toggle}><span className="lead">Change Password</span></ModalHeader>
      <ModalBody>
        <div className="mb-3">
            <label className="lead"><strong>Current Password:</strong></label><br />
            <input
              type="password"
              name="currentPassword"
              onChange={(e) => setCurrentPass(e.target.value)}
              style={{ width: '300px' }}
            />
          </div>
          <div className="mb-3">
            <label className="lead"><strong>New Password:</strong></label><br />
            <input
              type="password"
              name="NewPassword"
              onChange={(e) => setNewPass(e.target.value)}
              style={{ width: '300px' }}
            />
          </div>
          <div className="mb-3">
            <label className="lead"><strong>Confirm New Password:</strong></label><br />
            <input
              type="password"
              name="ConfirmNewPassword"
              onChange={(e) => setConfirmPass(e.target.value)}
              style={{ width: '300px' }}
            />
          </div>
      </ModalBody>
      <ModalFooter>
        <Button 
        style={{
            backgroundColor: '#383b40',
            color: '#FFFFFF'}} 
            onClick={toggle}>
            <span className="lead">Cancel</span>
        </Button>
        <Button style={{
            backgroundColor: '#7BC248',
            color: '#383b40'}}  
            onClick={handleApply}>
            <span className="lead">Apply</span>
        </Button>
      </ModalFooter>
    </Modal>
  );
}
