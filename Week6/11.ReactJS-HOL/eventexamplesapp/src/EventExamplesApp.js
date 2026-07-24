import React from 'react';
import './EventExamplesApp.css';

class EventExamplesApp extends React.Component {
  constructor(props) {
    super(props);
    this.state = {
      counter: 0,
      message: '',
      rupees: 0,
      euros: 0,
      convertedFromEuro: 0
    };
  }

  increment = () => {
    this.setState(prevState => ({
      counter: prevState.counter + 1
    }));
  }

  decrement = () => {
    this.setState(prevState => ({
      counter: prevState.counter - 1
    }));
  }

  incrementMultiple = () => {
    this.increment();
    this.showHello();
  }

  showHello = () => {
    this.setState({
      message: 'Hello - Static Message'
    });
  }

  sayWelcome = (param) => {
    this.setState({
      message: `Welcome ${param}`
    });
  }

  handlePress = (event) => {
    console.log('Synthetic Event triggered:', event.type);
    this.setState({
      message: 'I was clicked'
    });
  }

  handleRupeeChange = (e) => {
    const value = parseFloat(e.target.value) || 0;
    this.setState({
      rupees: value
    });
  }

  convertToEuro = () => {
    const euroValue = (this.state.rupees / 108).toFixed(2);
    this.setState({
      euros: euroValue,
      message: `${this.state.rupees} INR = ${euroValue} EUR`
    });
  }

  handleEuroChange = (e) => {
    const value = parseFloat(e.target.value) || 0;
    this.setState({
      euros: value
    });
  }

  convertToRupees = () => {
    const rupeeValue = (this.state.euros * 108).toFixed(2);
    this.setState({
      convertedFromEuro: rupeeValue,
      message: `${this.state.euros} EUR = ${rupeeValue} INR`
    });
  }

  render() {
    return (
      <div className="event-container">
        <h1>React Event Handling Examples</h1>

        <div className="section">
          <h2>Counter Example</h2>
          <div className="counter-display">{this.state.counter}</div>
          <button className="btn" onClick={this.increment}>Increment</button>
          <button className="btn" onClick={this.decrement}>Decrement</button>
        </div>

        <div className="section">
          <h2>Multiple Event Handlers</h2>
          <button className="btn" onClick={this.incrementMultiple}>
            Increment & Say Hello
          </button>
        </div>

        <div className="section">
          <h2>Welcome Message</h2>
          <button className="btn" onClick={() => this.sayWelcome('Welcome!')}>
            Say Welcome
          </button>
        </div>

        <div className="section">
          <h2>Synthetic Event Example</h2>
          <button className="btn" onPress={this.handlePress} onClick={this.handlePress}>
            Click Me (Synthetic Event)
          </button>
        </div>

        <div className="section">
          <h2>Currency Converter (INR to EUR)</h2>
          <div className="input-group">
            <label>Rupees:</label>
            <input 
              type="number" 
              value={this.state.rupees} 
              onChange={this.handleRupeeChange}
              placeholder="Enter amount in INR"
            />
            <button className="btn" onClick={this.convertToEuro}>
              Convert to Euro
            </button>
          </div>
          <div className="result">Euros: {this.state.euros}</div>
        </div>

        <div className="section">
          <h2>Currency Converter (EUR to INR)</h2>
          <div className="input-group">
            <label>Euros:</label>
            <input 
              type="number" 
              value={this.state.euros} 
              onChange={this.handleEuroChange}
              placeholder="Enter amount in EUR"
            />
            <button className="btn" onClick={this.convertToRupees}>
              Convert to Rupees
            </button>
          </div>
          <div className="result">Rupees: {this.state.convertedFromEuro}</div>
        </div>

        <div className="message-display">
          {this.state.message && <p>{this.state.message}</p>}
        </div>
      </div>
    );
  }
}

export default EventExamplesApp;
