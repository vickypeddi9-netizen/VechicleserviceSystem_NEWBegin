

import { useState } from "react";
function CustomerRegistration() {
    const [customer,setCustomer] = useState({
        name: "",
        email: "",
        phone: "",
        address: ""
    });

    const [submitted,setSubmitted] = useState(false);
    const nameUpdate=(event)=>{
        setCustomer({...customer,name:event.target.value});
    }
    const emailUpdate=(event)=>{
        setCustomer({...customer,email:event.target.value});
    }
    const phoneUpdate=(event)=>{
        setCustomer({...customer,phone:event.target.value});
    }
    const addressUpdate=(event)=>{
        setCustomer({...customer,address:event.target.value});
    }

    const registerCustomer=(event)=>{
        event.preventDefault();
        alert('Customer Registered Successfully');
        setSubmitted(true);
    }

    return (<div>
        <div className="registration-card">
            <h1>Customer Registration</h1>
            <form onSubmit={registerCustomer}>
                <div className="form-group">
                    <label htmlFor="name">Name</label>
                    <input type="text" id="name" value={customer.name} onChange={nameUpdate} />
                </div>
                <div className="form-group">
                    <label htmlFor="email">Email</label>
                    <input type="email" id="email" value={customer.email} onChange={emailUpdate} />
                </div>
                <div className="form-group">
                    <label htmlFor="phone">Phone</label>
                    <input type="tel" id="phone" value={customer.phone} onChange={phoneUpdate} />
                </div>
                <div className="form-group">
                    <label htmlFor="address">Address</label>
                    <input type="text" id="address" value={customer.address} onChange={addressUpdate} />
                </div>
       <div className="form-group">
                    <button type="submit">Register</button>
                </div>
            </form>
        </div>
    </div>)




}
export default CustomerRegistration;