import React, { useEffect } from 'react'
import { useState } from 'react';
import { deleteEmployee, listEmployees } from '../services/EmployeeService';
import { useNavigate } from 'react-router-dom';
export const ListEmployeeComponent = () => {
	const [employees, setEmployees] = useState([]);
	const navigate = useNavigate();
	useEffect(() => {
		async function fetchEmployees() {
			try {
				const res = await listEmployees();
				setEmployees(res.data);
			} catch (err) {
				console.log(err);
			}
		};
		fetchEmployees();
	}, []);
	function handleAddEmployee() {
		navigate('/add-employee');
	}
	function handleUpdate(id) {
		navigate(`/update-employee/${id}`);
	}
	function handleDelete(id) {
		deleteEmployee(id).then(() => {
			setEmployees(employees.filter(e => e.id !== id));
		}).catch((err) => {
			console.log(err);
		});
	}

	return (
		<div className='container'>
			<h2 className='text-center'>List of Employees</h2>
			<button className='btn btn-primary mb-2' onClick={handleAddEmployee}>Add Employee</button>
			<table className='table table-striped table-bordered'>
				<thead>
					<tr>
						<th>Employee Id</th> 
						<th>First Name</th>
						<th>Last Name</th>
						<th>Email Id</th>
						<th>Actions</th>
					</tr>
				</thead>
				<tbody>
					{
						employees.map(e => {
							return (
								<tr key={e.id}>
									<td>{e.id}</td>
									<td>{e.firstName}</td>
									<td>{e.lastName}</td>
									<td>{e.email}</td>
									<td>
										<button className='btn btn-info' onClick={() => handleUpdate(e.id)}>Update</button>
										<button style={{ marginLeft: "10px" }} className='btn btn-danger' onClick={() => handleDelete(e.id)}>Delete</button>
									</td>
								</tr>
							)
						})
					}
				</tbody>
			</table>
		</div>
	)
}
