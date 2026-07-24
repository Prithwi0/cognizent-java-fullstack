import React from 'react';
import './App.css';

const books = [
  { id: 1, title: 'Learning React', author: 'Alex Banks' },
  { id: 2, title: 'React Quickly', author: 'Azat Mardan' },
  { id: 3, title: 'Fullstack React', author: 'Anthony Accomazzo' }
];

const blogs = [
  { id: 'b1', title: 'Why React?', author: 'Jane Doe' },
  { id: 'b2', title: 'React Patterns', author: 'John Smith' }
];

const courses = [
  { id: 'c101', name: 'React Basics', duration: '3 weeks' },
  { id: 'c102', name: 'Advanced React', duration: '4 weeks' }
];

function BookDetails({ book }) {
  return (
    <div className="card">
      <h4>{book.title}</h4>
      <p className="muted">Author: {book.author}</p>
    </div>
  );
}

function BlogDetails({ blog }) {
  return (
    <div className="card">
      <h4>{blog.title}</h4>
      <p className="muted">By {blog.author}</p>
    </div>
  );
}

function CourseDetails({ course }) {
  return (
    <div className="card">
      <h4>{course.name}</h4>
      <p className="muted">Duration: {course.duration}</p>
    </div>
  );
}

export default function App() {
  const showCourses = true; // conditional rendering example

  return (
    <div className="app">
      <h1>Blogger App</h1>
      <p className="subtitle">Examples of conditional rendering, lists, keys and map()</p>

      <section>
        <h2>Books</h2>
        <div className="list">
          {books.map((b) => (
            <BookDetails key={b.id} book={b} />
          ))}
        </div>
      </section>

      <section>
        <h2>Blogs</h2>
        <div className="list">
          {blogs.length ? (
            blogs.map((bl) => <BlogDetails key={bl.id} blog={bl} />)
          ) : (
            <p>No blogs available</p>
          )}
        </div>
      </section>

      <section>
        <h2>Courses</h2>
        <div className="list">
          {showCourses ? (
            courses.map((c) => <CourseDetails key={c.id} course={c} />)
          ) : (
            <p>Courses are not available at the moment.</p>
          )}
        </div>
      </section>
    </div>
  );
}
