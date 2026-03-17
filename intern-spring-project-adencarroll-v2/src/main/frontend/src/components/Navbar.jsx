
import React, { useState } from 'react';
import logo from '../assets/logo.png';
import icon from '../assets/icon.png';
import cartIcon from '../assets/cart-icon.svg';
import { Link } from 'react-router-dom';
import {
  Collapse,
  Navbar,
  NavbarToggler,
  NavbarBrand,
  Nav,
  NavItem,
  NavLink,
  UncontrolledDropdown,
  DropdownToggle,
  DropdownMenu,
  DropdownItem,
  NavbarText,
} from 'reactstrap';

export default function MyNavbar(args) {
  const [isOpen, setIsOpen] = useState(false);

  const toggle = () => setIsOpen(!isOpen);

  return (
      <Navbar color="dark" dark expand="md" className="fixed-top w-100"{...args}>
        <NavbarBrand href="/">
            <img
                src={logo}
                width="250"
                height="40"
                className="d-inline-block align-top"
                alt="Fusion Logo"
                />
                </NavbarBrand>
        <NavbarToggler onClick={toggle} />
        <Collapse isOpen={isOpen} navbar>
          <Nav className="me-auto" navbar>
            <NavItem>
              <NavLink tag={Link} to="/"><span className="lead">Home Page</span></NavLink>
            </NavItem>
            <NavItem>
              <NavLink tag={Link} to="/signIn">
                <span className="lead">Login</span>
              </NavLink>
            </NavItem>
            <NavItem>
              <NavLink tag={Link} to="/signUp">
                <span className="lead">Sign Up</span>
              </NavLink>
            </NavItem>
            <NavItem>
              <NavLink tag={Link} to="/shopdashboard">
                <span className="lead">Shop Dashboard</span>
              </NavLink>
            </NavItem>
            <NavItem>
              <NavLink tag={Link} to="/Account">
                <span className="lead">Account</span>
              </NavLink>
            </NavItem>
            <UncontrolledDropdown nav inNavbar>
              <DropdownToggle nav caret>
                <span className="lead">Options</span>
              </DropdownToggle>
              <DropdownMenu right>
                <DropdownItem><span className="lead">Option 1</span></DropdownItem>
                <DropdownItem><span className="lead">Option 2</span></DropdownItem>
                <DropdownItem divider />
                <DropdownItem><span className="lead">Reset</span></DropdownItem>
              </DropdownMenu>
            </UncontrolledDropdown> 
            </Nav>
            <Nav className="ms-auto" navbar>
              <NavItem>
              <NavLink tag={Link} to="/cart">
                  <span className="lead">Cart</span>
                  <img src={cartIcon} alt="Cart" width={28} height={28} />
                </NavLink>
              </NavItem>
            </Nav>
        </Collapse>
      </Navbar>
  );
}