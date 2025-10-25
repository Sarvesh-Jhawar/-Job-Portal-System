// Example: handle job application form submission
function applyJob(jobId) {
    fetch('/api/applications', {
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify({jobId: jobId})
    })
    .then(response => response.json())
    .then(data => alert('Applied successfully!'))
    .catch(error => console.error('Error:', error));
}
