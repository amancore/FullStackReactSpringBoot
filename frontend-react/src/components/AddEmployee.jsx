import { useNavigate, useParams } from "react-router-dom";
import { addEmployee, getEmployeeById, updateEmployee } from "../services/EmployeeService"
import { useEffect, useState } from "react"
const AddEmployee = () => {
	const [firstName, setFirstName] = useState("");
	const [lastName, setLastName] = useState("");
	const [email, setEmail] = useState("");
	const navigate = useNavigate();
	const [error, setError] = useState({ firstName: "", lastName: "", email: "" });
	const { id } = useParams();

	useEffect(() => {
		if (id) {
			getEmployeeById(id).then((res) => {
				const employee = res.data;
				setFirstName(employee.firstName);
				setLastName(employee.lastName);
				setEmail(employee.email);
			}).catch((err) => {
				console.log(err);
			});
		}
	}, [id]);
	function validate() {
		let isValid = true;
		const errorCopy = { ...error };
		if (firstName.trim() === "") {
			errorCopy.firstName = "First Name is required";
			isValid = false;
		}
		if (lastName.trim() === "") {
			errorCopy.lastName = "Last Name is required";
			isValid = false;
		}
		if (email.trim() === "") {
			errorCopy.email = "Email is required";
			isValid = false;
		}
		setError(errorCopy);
		return isValid;
	}
	function handleSaveUpdate(e) {
		e.preventDefault();
		if (!validate()) {
			return;
		}
		const employee = { firstName, lastName, email };
		if (id) {
			updateEmployee(id, employee).then(() => {
				navigate('/employees');
			}).catch((err) => {
				console.log(err);
				alert("Error while updating employee");
			});
		} else {
			addEmployee(employee).then(() => {
				navigate('/employees');
			}
			).catch((err) => {
				console.log(err);
				alert("Error while adding employee");
			}); 
		}
	}
	function PageTitle() {
		if (id) {
			return <h3 className="text-center">Update Employee</h3>;
		} else {
			return <h3 className="text-center">Add Employee</h3>;
		}
	}
	return ( 
		<div className="container">
			<div className="row">
				<div className="card col-md-6 offset-md-3 offset-md-3">
					{PageTitle()}
					<div className="card-body">
						<form>
							<div className="form-group mb-2">
								<label className="form-label">First Name :</label>
								<input type="text" placeholder="Enter First Name" name="firstName" className="form-control" value={firstName} onChange={(e) => setFirstName(e.target.value)} />
								{error.firstName && <small className="text-danger">{error.firstName}</small>}
							</div>

							<div className="form-group mb-2">
								<label className="form-label">Last Name :</label>
								<input type="text" placeholder="Enter Last Name" name="lastName" className="form-control" value={lastName} onChange={(e) => setLastName(e.target.value)} />
								{error.lastName && <small className="text-danger">{error.lastName}</small>}
							</div>

							<div className="form-group mb-2">
								<label className="form-label">Email :</label>
								<input type="text" placeholder="Enter Email" name="email" className="form-control" value={email} onChange={(e) => setEmail(e.target.value)} />
								{error.email && <small className="text-danger">{error.email}</small>}
							</div>

						</form>
					</div>
					<button className="btn btn-success" onClick={handleSaveUpdate}>Save</button>
				</div>
			</div>
		</div>
	)
}

export default AddEmployee