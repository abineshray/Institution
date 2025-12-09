import axios from "axios";
import { useNavigate } from "react-router-dom";
import { useState } from "react";
import { useEffect } from "react";
import 'bootstrap/dist/css/bootstrap.min.css';

function Post(){
  const navigate = useNavigate();

  const[Institution, setInstitution] = useState({name:'',age:0,dpt:'',gender:'',location:'',fees:0})

  function postData(){
    axios
    .post(`http://localhost:8080/institution/postData1`,Institution)
    .then(()=>{
      alert("Saved Successfully");
      setInstitution({
        name:'',
        age:0,
        dpt:'',
        gender:'',
        location:'',
        fees:0
      });
      navigate("/");
    })
      .catch((error)=>console.error(error));
  }

  const labelWidth = {width : "115px"};

  const boxWidth = {width : "200px"};

  return(
    <div>

      <div>
        <label className="text-dark fw-bold text-center fs-4">Please Enter The Details:</label>
      </div>

      <br />
      <h1 className="text-primary fw-bold text-center fs-1">{Institution.name}</h1>
      <br />

      <div className="d-flex align-items-center mb-3">
        <label className="me-3 fw-bold" style={labelWidth}>Name &#x261B; </label>
        <input
        type="text"
        className="form-control"
        style={boxWidth}
        value={Institution.name}
        onChange={(i)=> setInstitution({...Institution,name:i.target.value})}
      />
      </div>

      <div className="d-flex align-items-center mb-3">
        <label className="me-3 fw-bold" style={labelWidth}>Age &#x261B; </label>
        <input
      type="number"
      className="form-control"
      style={boxWidth}
      value={Institution.age ===0 ? "" : Institution.age}
      onChange={(i)=> setInstitution({...Institution,age: Number(i.target.value)})}
      />
      </div>

      <div className="d-flex align-items-center mb-3">
      <label className="me-3 fw-bold" style={labelWidth}>Department &#x261B; </label>
        <input
      type="text"
      className="form-control"
      style={boxWidth}
      value={Institution.dpt}
      onChange={(i)=> setInstitution({...Institution,dpt:i.target.value})}
      />
      </div>

      <div className="d-flex align-items-center mb-3">
        <label className="me-3 fw-bold" style={labelWidth}>Gender &#x261B; </label>
        <input
      type="text"
      className="form-control"
      style={boxWidth}
      value={Institution.gender}
      onChange={(i)=> setInstitution({...Institution,gender:i.target.value})}
      />
      </div>

      <div className="d-flex align-items-center mb-3">
        <label className="me-3 fw-bold" style={labelWidth}>Location &#x261B; </label>
        <input
      type="text"
      className="form-control"
      style={boxWidth}
      value={Institution.location}
      onChange={(i)=> setInstitution({...Institution,location:i.target.value})}
      />
      </div>

      <div className="d-flex align-items-center mb-3">
        <label className="me-3 fw-bold" style={labelWidth}>Amount &#x261B; </label>
        <input
      type="number"
      className="form-control"
      style={boxWidth}
      value={Institution.fees ===0 ? "" : Institution.fees}
      onChange={(i)=> setInstitution({...Institution,fees: Number(i.target.value)})}
      />
      </div>

      <div>
        <button className="btn btn-success px-4 py-2 fw-bold"
        onClick={()=> postData()}>
        Save
      </button>
      </div>

    </div>
  );
}
export default Post;