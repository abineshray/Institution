import axios from "axios";
import { useNavigate } from "react-router-dom";
import { useState } from "react";
import { useEffect } from "react";

function List(){
  const navigate = useNavigate();

  const[Institution, setInstitution] = useState([]);

  function getData(){
    axios
    .get(`http://localhost:8080/institution/getData`)
    .then((response)=>{setInstitution(response.data)})
    .catch((error)=>{console.error(error)});
  }

  useEffect(()=>{getData();},[]);

  const getUpdate = (id)=>{
    navigate(`/update/${id}`);
  }

  const getPost=()=>{
    navigate(`/post`);
  }

  const getView=(id)=>{
    navigate(`/view/${id}`);
  }

  function getDelete(id) {
    axios
    .delete(`http://localhost:8080/institution/deleteData/${id}`)
    .then(()=>{
      alert("Deleted Successfully");
      getData();
  })
    .catch((error)=>console.log(error));
  }
  return(
    <div>
      <table className="table table-bordered table-striped text-center align-middle">
        <thead className="table-dark">
          <tr>
            <th>ID</th>
            <th>NAME</th>
            <th>AGE</th>
            <th>GENDER</th>
            <th>DEPARTMENT</th>
            <th>LOCATION</th>
            <th>AMOUNT</th>
            <th>ACTIONS</th>
          </tr>
        </thead>
        <tbody>
  {Institution.map((ins) => (
    <tr key={ins.id}>
      <td>{ins.id}</td>
      <td>{ins.name}</td>
      <td>{ins.age}</td>
      <td>{ins.gender}</td>
      <td>{ins.dpt}</td>
      <td>{ins.location}</td>
      <td>{ins.fees}</td>
      <td>
        <button className="btn btn-warning btn-sm me-2" onClick={() => getUpdate(ins.id)}>Update</button>
        <button className="btn btn-info btn-sm me-2" onClick={() => getView(ins.id)}>View</button>
        <button className="btn btn-danger btn-sm" onClick={()=>getDelete(ins.id)}>Delete</button>
      </td>
    </tr>
  ))}
</tbody>
      </table>
      <div>
        <button className="btn btn-success mt-3" onClick={getPost}>
        Post
      </button>
      </div>
    </div>
  );
}
export default List;