    let http = require('http');
http.createServer(function (req, res) {
  res.writeHead(200, {'Content-Type': 'text/html'});
  res.end('Hello World!');
}).listen(8080);

const http = require('node:http');
const { randomUUID } = require('node:crypto');

// Temporary storage for simulated payments
const payments = [];

// Helper function for JSON responses
function sendJson(res, statusCode, data) {
  res.writeHead(statusCode, {
    'Content-Type': 'application/json'
  });

  res.end(JSON.stringify(data));
}

// Create our HTTP server
const server = http.createServer((req, res) => {

  // Endpoint 1: Health check
  if (req.method === 'GET' && req.url === '/health') {
    return sendJson(res, 200, {
      service: 'IPOFIP Payment API',
      status: 'operational'
    });
  }

  // Endpoint 2: Create a payment
  if (req.method === 'POST' && req.url === '/payments') {

    let body = '';

    // Collect incoming request data
    req.on('data', chunk => {
      body += chunk;
    });

    // Process the complete request body
    req.on('end', () => {

      let paymentData;

      // Parse JSON
      try {
        paymentData = JSON.parse(body);
      } catch (error) {
        return sendJson(res, 400, {
          error: 'Invalid JSON'
        });
      }

      const { amountMinor, currency, beneficiary } = paymentData;

      // Validate payment information
      if (
        !Number.isSafeInteger(amountMinor) ||
        amountMinor <= 0 ||
        typeof currency !== 'string' ||
        !['NGN', 'USD', 'GHS', 'KES'].includes(currency) ||
        typeof beneficiary !== 'string' ||
        beneficiary.trim().length === 0
      ) {
        return sendJson(res, 400, {
          error: 'Invalid payment information'
        });
      }

      // Create the payment record
      const payment = {
        id: randomUUID(),
        amountMinor,
        currency,
        beneficiary: beneficiary.trim(),
        status: 'RECEIVED',
        createdAt: new Date().toISOString()
      };

      // Store the simulated payment
      payments.push(payment);

      // Return successful creation response
      return sendJson(res, 201, {
        message: 'Payment request received',
        payment
      });
    });

    return;
  }

  // Handle unknown endpoints
  return sendJson(res, 404, {
    error: 'Endpoint not found'
  });
});

// Start the server
server.listen(8080, () => {
  console.log('IPOFIP Payment API running on port 8080');
});
