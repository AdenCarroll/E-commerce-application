
import React, { useState } from "react";
import {
  Modal,
  ModalHeader,
  ModalBody,
  ModalFooter,
  Button,
  FormGroup,
  Label,
  Input,
} from "reactstrap";

export default function FilterModal({ isOpen, toggle, onApply }) {
  const [selectedCategories, setSelectedCategories] = useState([]);

  function handleCheckboxChange(event) {
  const { value, checked } = event.target;
  if (checked) {
    setSelectedCategories((prev) => [...prev, value]);
  }
};

  function handleApply() { 
    onApply(selectedCategories);
    toggle();
  };

  return (
    <Modal isOpen={isOpen} toggle={toggle} centered>
      <ModalHeader toggle={toggle}><span className="lead">Apply Category Filter</span></ModalHeader>
      <ModalBody>
        <FormGroup check>
          <Label check>
            <Input
              type="checkbox"
              value="ELECTRONICS"
              onChange={handleCheckboxChange}
            />{" "}
            Electronics
          </Label>
        </FormGroup>
        <FormGroup check>
          <Label check>
            <Input
              type="checkbox"
              value="COLLECTABLES"
              onChange={handleCheckboxChange}
            />{" "}
            Collectables
          </Label>
        </FormGroup>
        <FormGroup check>
          <Label check>
            <Input
              type="checkbox"
              value="ACCESSORIES"
              onChange={handleCheckboxChange}
            />{" "}
            Accessories
          </Label>
        </FormGroup>
      </ModalBody>
      <ModalFooter>
        <Button color="warning" onClick={() => {setSelectedCategories([]); onApply([]); toggle();}}>
            <span className="lead">Clear Filters</span>
        </Button>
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
