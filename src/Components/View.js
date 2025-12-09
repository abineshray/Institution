import axios from "axios";
import { useParams } from "react-router-dom";
import { useState } from "react";
import { useEffect } from "react";

function View(){

  const {id} = useParams();

  const[Institution, setInstitution] = useState({name:'',age:0,dpt:'',gender:'',location:'',fees:0});

  useEffect(()=>{
    axios
    .get(`http://localhost:8080/institution/getData1/${id}`)
    .then((response)=>{
      setInstitution(response.data)
    })
    .catch((e)=>console.error(e));
  }, [id]);

  return(
    <div
  className="d-flex justify-content-center align-items-center min-vh-100"
  style={{ backgroundColor: "#f0f4f8" }}
>
  <div
    className="card shadow-lg p-4 text-center"
    style={{
      minWidth: "400px",
      backgroundColor: "#ffffff",
      borderRadius: "15px",
      color: "#343a40"
    }}
  >
    <h1 className="mb-4" style={{ color: "#0077b6", fontWeight: "700" }}>
      Student Details
    </h1>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2780; ID &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.id}</span>
    </div>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2781; NAME &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.name}</span>
    </div>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2782; AGE &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.age}</span>
    </div>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2783; GENDER &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.gender}</span>
    </div>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2784; DEPARTMENT &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.dpt}</span>
    </div>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2785; LOCATION &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.location}</span>
    </div>

    <div className="mb-3">
      <span className="fw-bold fs-5">&#x2786; AMOUNT &#x2799; </span>
      <span className="fs-5 fw-semibold">{Institution.fees}</span>
    </div>
  </div>
</div>

  );
}
export default View;