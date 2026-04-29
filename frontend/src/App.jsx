import { useState, useEffect } from 'react';

const API_URL = '/students';

function App() {
  const [students, setStudents] = useState([]);
  const [formData, setFormData] = useState({ name: '', email: '', course: '' });
  const [editingId, setEditingId] = useState(null);

  // Fetch all students on load
  useEffect(() => {
    fetchStudents();
  }, []);

  const fetchStudents = async () => {
    try {
      const response = await fetch(API_URL);
      if (response.ok) {
        const data = await response.json();
        setStudents(data);
      }
    } catch (error) {
      console.error('Error fetching students:', error);
    }
  };

  const handleInputChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingId) {
        // Update existing student
        await fetch(`${API_URL}/${editingId}`, {
          method: 'PUT',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(formData)
        });
      } else {
        // Create new student
        await fetch(API_URL, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(formData)
        });
      }
      
      // Reset form and refresh list
      setFormData({ name: '', email: '', course: '' });
      setEditingId(null);
      fetchStudents();
    } catch (error) {
      console.error('Error saving student:', error);
    }
  };

  const handleEdit = (student) => {
    setFormData({
      name: student.name,
      email: student.email,
      course: student.course
    });
    setEditingId(student.id);
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this student?')) {
      try {
        await fetch(`${API_URL}/${id}`, {
          method: 'DELETE'
        });
        fetchStudents();
      } catch (error) {
        console.error('Error deleting student:', error);
      }
    }
  };

  const handleCancelEdit = () => {
    setFormData({ name: '', email: '', course: '' });
    setEditingId(null);
  };

  return (
    <>
      <div className="header">
        <h1>Student Portal</h1>
        <p>Manage your students with elegance</p>
      </div>

      <div className="app-container">
        {/* Left Side: Form */}
        <div className="glass-panel">
          <h2>{editingId ? 'Edit Student' : 'Add New Student'}</h2>
          <form onSubmit={handleSubmit} style={{ marginTop: '1.5rem' }}>
            <div className="form-group">
              <label htmlFor="name">Full Name</label>
              <input
                type="text"
                id="name"
                name="name"
                className="form-control"
                value={formData.name}
                onChange={handleInputChange}
                required
                placeholder="e.g. Ujjwal Agrawal"
              />
            </div>
            
            <div className="form-group">
              <label htmlFor="email">Email Address</label>
              <input
                type="email"
                id="email"
                name="email"
                className="form-control"
                value={formData.email}
                onChange={handleInputChange}
                required
                placeholder="e.g. ujjwal@example.com"
              />
            </div>

            <div className="form-group">
              <label htmlFor="course">Course</label>
              <input
                type="text"
                id="course"
                name="course"
                className="form-control"
                value={formData.course}
                onChange={handleInputChange}
                required
                placeholder="e.g. Computer Science"
              />
            </div>

            <button type="submit" className="btn btn-primary">
              {editingId ? 'Update Student' : 'Add Student'}
            </button>
            
            {editingId && (
              <button 
                type="button" 
                className="btn" 
                onClick={handleCancelEdit}
                style={{ marginTop: '0.75rem', background: 'rgba(255,255,255,0.1)' }}
              >
                Cancel
              </button>
            )}
          </form>
        </div>

        {/* Right Side: Student List */}
        <div className="glass-panel">
          <h2 style={{ marginBottom: '1.5rem' }}>Enrolled Students</h2>
          
          <div className="student-grid">
            {students.length === 0 ? (
              <div className="empty-state">
                <p>No students found. Add one to get started!</p>
              </div>
            ) : (
              students.map(student => (
                <div key={student.id} className="student-card">
                  <div className="student-info">
                    <h3>{student.name}</h3>
                    <p><strong>Email:</strong> {student.email}</p>
                    <p><strong>Course:</strong> {student.course}</p>
                  </div>
                  <div className="student-actions">
                    <button 
                      className="btn btn-edit"
                      onClick={() => handleEdit(student)}
                    >
                      Edit
                    </button>
                    <button 
                      className="btn btn-danger"
                      onClick={() => handleDelete(student.id)}
                    >
                      Delete
                    </button>
                  </div>
                </div>
              ))
            )}
          </div>
        </div>
      </div>
    </>
  );
}

export default App;
