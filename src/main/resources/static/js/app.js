// Health Risk Predictor - Main JavaScript Application

let currentUser = null;
let currentAssessment = null;
const API_BASE_URL = '/api';

// Build Basic Auth header from stored credentials
function getAuthHeader() {
    const username = localStorage.getItem('username');
    const password = localStorage.getItem('password');
    if (username && password) {
        return 'Basic ' + btoa(username + ':' + password);
    }
    return null;
}

function authHeaders() {
    const auth = getAuthHeader();
    const headers = { 'Content-Type': 'application/json' };
    if (auth) headers['Authorization'] = auth;
    return headers;
}

// Initialize Application
document.addEventListener('DOMContentLoaded', function () {
    checkAuth();
    setupEventListeners();
});

function setupEventListeners() {
    document.getElementById('loginForm').addEventListener('submit', handleLogin);
    document.getElementById('registerForm').addEventListener('submit', handleRegister);
    document.getElementById('assessmentForm').addEventListener('submit', handleAssessment);
    document.getElementById('weight').addEventListener('input', calculateBMI);
    document.getElementById('height').addEventListener('input', calculateBMI);
}

// Check Authentication on page load
async function checkAuth() {
    const username = localStorage.getItem('username');
    const password = localStorage.getItem('password');
    if (!username || !password) return;

    try {
        const response = await fetch(`${API_BASE_URL}/auth/me`, {
            headers: { 'Authorization': 'Basic ' + btoa(username + ':' + password) }
        });
        if (response.ok) {
            currentUser = await response.json();
            showDashboard();
        } else {
            localStorage.removeItem('username');
            localStorage.removeItem('password');
        }
    } catch (e) {
        // not logged in
    }
}

function showLogin() {
    document.getElementById('loginSection').style.display = 'block';
    document.getElementById('registerSection').style.display = 'none';
    document.getElementById('dashboardSection').style.display = 'none';
}

function showRegister() {
    document.getElementById('loginSection').style.display = 'none';
    document.getElementById('registerSection').style.display = 'block';
    document.getElementById('dashboardSection').style.display = 'none';
}

function showDashboard() {
    document.getElementById('loginSection').style.display = 'none';
    document.getElementById('registerSection').style.display = 'none';
    document.getElementById('dashboardSection').style.display = 'block';
    document.getElementById('navDashboard').style.display = 'block';
    document.getElementById('navLogout').style.display = 'block';
    document.getElementById('navLogin').style.display = 'none';
    document.getElementById('navRegister').style.display = 'none';
    loadRecentAssessments();
    updateQuickStats();
}

// Login Handler
async function handleLogin(e) {
    e.preventDefault();

    const username = document.getElementById('loginUsername').value;
    const password = document.getElementById('loginPassword').value;

    try {
        const response = await fetch(`${API_BASE_URL}/auth/login`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, password })
        });

        if (response.ok) {
            currentUser = await response.json();
            localStorage.setItem('username', username);
            localStorage.setItem('password', password);
            showDashboard();
        } else {
            const err = await response.json();
            alert(err.error || 'Invalid credentials. Please try again.');
        }
    } catch (error) {
        console.error('Login error:', error);
        alert('Login failed. Please check your credentials.');
    }
}

// Register Handler
async function handleRegister(e) {
    e.preventDefault();

    const firstName = document.getElementById('regFirstName').value;
    const lastName = document.getElementById('regLastName').value;
    const username = document.getElementById('regUsername').value;
    const email = document.getElementById('regEmail').value;
    const password = document.getElementById('regPassword').value;
    const confirmPassword = document.getElementById('regConfirmPassword').value;

    if (password !== confirmPassword) {
        alert('Passwords do not match!');
        return;
    }

    try {
        const response = await fetch(`${API_BASE_URL}/auth/register`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({ username, email, password, firstName, lastName })
        });

        if (response.ok) {
            alert('Registration successful! Please login.');
            showLogin();
        } else {
            const err = await response.json();
            alert(err.error || err.message || 'Registration failed. Please try again.');
        }
    } catch (error) {
        console.error('Registration error:', error);
        alert('Registration failed. Please try again.');
    }
}

// Logout
function logout() {
    currentUser = null;
    localStorage.removeItem('username');
    localStorage.removeItem('password');
    showLogin();
}

// Calculate BMI
function calculateBMI() {
    const weight = parseFloat(document.getElementById('weight').value);
    const height = parseFloat(document.getElementById('height').value);
    if (weight && height && height > 0) {
        const bmi = (weight / (height * height)).toFixed(2);
        document.getElementById('calculatedBmi').textContent = bmi;
        document.getElementById('bmiDisplay').style.display = 'block';
    } else {
        document.getElementById('bmiDisplay').style.display = 'none';
    }
}

// Handle Assessment Form — calculate locally, do NOT save yet
function handleAssessment(e) {
    e.preventDefault();

    const weight = parseFloat(document.getElementById('weight').value);
    const height = parseFloat(document.getElementById('height').value);
    const bmi = Math.round((weight / (height * height)) * 100) / 100;

    currentAssessment = {
        age: parseInt(document.getElementById('age').value),
        weight,
        height,
        bmi,
        systolicBp: parseInt(document.getElementById('systolicBp').value),
        diastolicBp: parseInt(document.getElementById('diastolicBp').value),
        glucoseLevel: document.getElementById('glucoseLevel').value ? parseFloat(document.getElementById('glucoseLevel').value) : null,
        cholesterolLevel: document.getElementById('cholesterolLevel').value ? parseFloat(document.getElementById('cholesterolLevel').value) : null
    };

    // Calculate risk score locally (mirrors backend logic)
    let score = 0;
    const { age, bmi: b, systolicBp, glucoseLevel, cholesterolLevel } = currentAssessment;
    if (age >= 60) score += 20; else if (age >= 45) score += 10; else if (age >= 30) score += 5;
    if (b >= 35) score += 20; else if (b >= 30) score += 15; else if (b >= 25) score += 10;
    if (systolicBp >= 180) score += 20; else if (systolicBp >= 160) score += 15; else if (systolicBp >= 140) score += 10;
    if (glucoseLevel >= 200) score += 15; else if (glucoseLevel >= 140) score += 10;
    if (cholesterolLevel >= 240) score += 10; else if (cholesterolLevel >= 200) score += 5;
    score = Math.min(100, score);

    currentAssessment.riskScore = score;
    currentAssessment.riskLevel = score < 30 ? 'Low' : score < 60 ? 'Medium' : 'High';
    currentAssessment.saved = false;

    displayAssessmentResult(currentAssessment);

    // Reset save button state
    const saveBtn = document.getElementById('saveBtn');
    saveBtn.disabled = false;
    saveBtn.innerHTML = '<i class="fas fa-save me-2"></i>Save Assessment';
    saveBtn.className = 'btn btn-success btn-lg w-100';
}

// Save Assessment to backend
async function saveAssessment() {
    if (!currentAssessment) { alert('No assessment to save!'); return; }
    if (currentAssessment.saved) { alert('Already saved!'); return; }

    const saveBtn = document.getElementById('saveBtn');
    saveBtn.disabled = true;
    saveBtn.innerHTML = '<i class="fas fa-spinner fa-spin me-2"></i>Saving...';

    try {
        const response = await fetch(`${API_BASE_URL}/assessments`, {
            method: 'POST',
            headers: authHeaders(),
            body: JSON.stringify({
                age: currentAssessment.age,
                weight: currentAssessment.weight,
                height: currentAssessment.height,
                systolicBp: currentAssessment.systolicBp,
                diastolicBp: currentAssessment.diastolicBp,
                glucoseLevel: currentAssessment.glucoseLevel,
                cholesterolLevel: currentAssessment.cholesterolLevel
            })
        });

        if (response.ok) {
            const saved = await response.json();
            currentAssessment = { ...currentAssessment, ...saved, saved: true };
            saveBtn.innerHTML = '<i class="fas fa-check-circle me-2"></i>Saved Successfully!';
            saveBtn.className = 'btn btn-outline-success btn-lg w-100';
            loadRecentAssessments();
            updateQuickStats();
        } else {
            const err = await response.json();
            saveBtn.disabled = false;
            saveBtn.innerHTML = '<i class="fas fa-save me-2"></i>Save Assessment';
            alert(err.message || 'Failed to save. Please try again.');
        }
    } catch (error) {
        console.error('Save error:', error);
        saveBtn.disabled = false;
        saveBtn.innerHTML = '<i class="fas fa-save me-2"></i>Save Assessment';
        alert('Failed to save. Please try again.');
    }
}

// Display Assessment Result
function displayAssessmentResult(assessment) {
    const riskScore = assessment.riskScore;
    const riskLevel = assessment.riskLevel;

    document.getElementById('riskScore').textContent = riskScore.toFixed(2);
    document.getElementById('riskLevel').textContent = riskLevel;

    const riskAlert = document.getElementById('riskAlert');
    const resultHeader = document.getElementById('resultHeader');

    if (riskLevel === 'Low') {
        riskAlert.className = 'alert alert-success';
        resultHeader.className = 'card-header bg-success text-white';
    } else if (riskLevel === 'Medium') {
        riskAlert.className = 'alert alert-warning';
        resultHeader.className = 'card-header bg-warning text-dark';
    } else {
        riskAlert.className = 'alert alert-danger';
        resultHeader.className = 'card-header bg-danger text-white';
    }

    const recommendations = generateRecommendations(assessment);
    const recommendationsList = document.getElementById('recommendationsList');
    recommendationsList.innerHTML = '';
    recommendations.forEach(rec => {
        const li = document.createElement('li');
        li.className = 'list-group-item';
        li.textContent = rec;
        recommendationsList.appendChild(li);
    });

    document.getElementById('resultSection').style.display = 'block';

    // Render treatment plan below recommendations
    renderTreatmentPlan(assessment);
}

// Generate Recommendations
function generateRecommendations(assessment) {
    const recommendations = [];

    if (assessment.bmi >= 30) {
        recommendations.push('Consider consulting a nutritionist for weight management');
        recommendations.push('Aim for at least 150 minutes of moderate exercise per week');
    } else if (assessment.bmi >= 25) {
        recommendations.push('Maintain a balanced diet with portion control');
        recommendations.push('Incorporate more fruits and vegetables into your meals');
    }

    if (assessment.systolicBp >= 140 || assessment.diastolicBp >= 90) {
        recommendations.push('Monitor your blood pressure regularly');
        recommendations.push('Reduce sodium intake and increase potassium-rich foods');
        recommendations.push('Consider consulting a healthcare provider');
    }

    if (assessment.glucoseLevel && assessment.glucoseLevel >= 140) {
        recommendations.push('Monitor your blood sugar levels');
        recommendations.push('Reduce sugar and refined carbohydrate intake');
    }

    if (assessment.cholesterolLevel && assessment.cholesterolLevel >= 200) {
        recommendations.push('Limit saturated and trans fats in your diet');
        recommendations.push('Increase fiber intake with whole grains and legumes');
    }

    if (assessment.age >= 45) {
        recommendations.push('Schedule regular health check-ups');
        recommendations.push('Stay up to date with preventive screenings');
    }

    if (recommendations.length === 0) {
        recommendations.push('Maintain a healthy lifestyle with balanced diet and regular exercise');
        recommendations.push('Get adequate sleep (7-9 hours per night)');
        recommendations.push('Manage stress through mindfulness or relaxation techniques');
    }

    return recommendations;
}

// Generate Treatment Plan (medicines + cost + lifestyle + diet)
function generateTreatmentPlan(assessment) {
    const medicines = [];
    const lifestyle = [];
    const diet = [];

    // --- Blood Pressure ---
    if (assessment.systolicBp >= 180 || assessment.diastolicBp >= 110) {
        medicines.push({ condition: 'Severe Hypertension', medicine: 'Amlodipine 10mg + Losartan 50mg', cost: 600 });
        lifestyle.push('Strict bed rest and immediate doctor visit');
    } else if (assessment.systolicBp >= 140 || assessment.diastolicBp >= 90) {
        medicines.push({ condition: 'Hypertension', medicine: 'Amlodipine 5mg (Norvasc)', cost: 350 });
        lifestyle.push('Limit salt to less than 5g/day');
        lifestyle.push('30 min brisk walk daily');
        diet.push('Eat bananas, spinach, sweet potatoes (high potassium)');
        diet.push('Avoid pickles, processed foods, and canned soups');
    }

    // --- Blood Sugar / Glucose ---
    if (assessment.glucoseLevel && assessment.glucoseLevel >= 200) {
        medicines.push({ condition: 'Diabetes (High)', medicine: 'Metformin 500mg + Glipizide 5mg', cost: 500 });
        lifestyle.push('Check blood sugar twice daily');
        diet.push('Avoid sugar, white rice, maida, sweets');
        diet.push('Eat small meals every 3 hours');
    } else if (assessment.glucoseLevel && assessment.glucoseLevel >= 140) {
        medicines.push({ condition: 'Pre-Diabetes', medicine: 'Metformin 500mg (Glycomet)', cost: 200 });
        lifestyle.push('Walk 45 minutes after meals');
        diet.push('Replace white rice with brown rice or millets');
        diet.push('Include bitter gourd (karela) juice in morning');
    }

    // --- Cholesterol ---
    if (assessment.cholesterolLevel && assessment.cholesterolLevel >= 240) {
        medicines.push({ condition: 'High Cholesterol', medicine: 'Atorvastatin 20mg (Lipitor)', cost: 400 });
        diet.push('Avoid fried food, ghee, butter, red meat');
        diet.push('Eat oats, flaxseeds, walnuts daily');
    } else if (assessment.cholesterolLevel && assessment.cholesterolLevel >= 200) {
        medicines.push({ condition: 'Borderline Cholesterol', medicine: 'Rosuvastatin 10mg (Crestor)', cost: 300 });
        diet.push('Use olive oil or mustard oil for cooking');
        diet.push('Eat more fiber: apples, oats, beans');
    }

    // --- BMI / Obesity ---
    if (assessment.bmi >= 35) {
        medicines.push({ condition: 'Obesity', medicine: 'Orlistat 120mg (Xenical)', cost: 800 });
        lifestyle.push('Join a supervised weight loss program');
        lifestyle.push('Avoid all sugary drinks and fast food');
        diet.push('High protein, low carb diet (eggs, dal, chicken)');
    } else if (assessment.bmi >= 30) {
        lifestyle.push('Cardio exercise 5 days/week (cycling, swimming)');
        diet.push('Reduce portion size by 25%, eat slowly');
        diet.push('Drink 3 liters of water daily');
    } else if (assessment.bmi >= 25) {
        lifestyle.push('Daily 30-minute walk or yoga');
        diet.push('Avoid late-night eating after 8 PM');
    }

    // --- Age-related ---
    if (assessment.age >= 60) {
        medicines.push({ condition: 'Preventive (Senior)', medicine: 'Vitamin D3 + Calcium + B12 supplements', cost: 250 });
        lifestyle.push('Annual full body health check-up');
        lifestyle.push('Light stretching and balance exercises daily');
    } else if (assessment.age >= 45) {
        lifestyle.push('Annual ECG and lipid profile test');
    }

    // --- General for all ---
    lifestyle.push('Sleep 7–9 hours every night');
    lifestyle.push('Avoid smoking and limit alcohol');
    diet.push('Drink warm water with lemon every morning');
    diet.push('Eat 5 servings of fruits and vegetables daily');

    // If no specific medicines needed
    if (medicines.length === 0) {
        medicines.push({ condition: 'General Wellness', medicine: 'Multivitamin (Supradyn / Revital)', cost: 150 });
    }

    return { medicines, lifestyle, diet };
}

// Render Treatment Plan into the page
function renderTreatmentPlan(assessment) {
    const { medicines, lifestyle, diet } = generateTreatmentPlan(assessment);

    // Medicines table
    const tbody = document.getElementById('medicineTableBody');
    tbody.innerHTML = '';
    let total = 0;
    medicines.forEach(m => {
        total += m.cost;
        tbody.innerHTML += `
            <tr>
                <td>${m.condition}</td>
                <td><i class="fas fa-pills text-danger me-1"></i>${m.medicine}</td>
                <td>₹${m.cost}</td>
            </tr>`;
    });
    document.getElementById('totalCost').textContent = '₹' + total + ' / month';

    // Lifestyle list
    const lifestyleList = document.getElementById('lifestyleList');
    lifestyleList.innerHTML = '';
    lifestyle.forEach(item => {
        lifestyleList.innerHTML += `<li class="list-group-item"><i class="fas fa-check-circle text-success me-2"></i>${item}</li>`;
    });

    // Diet list
    const dietList = document.getElementById('dietList');
    dietList.innerHTML = '';
    diet.forEach(item => {
        dietList.innerHTML += `<li class="list-group-item"><i class="fas fa-leaf text-primary me-2"></i>${item}</li>`;
    });
}

// Load Recent Assessments
async function loadRecentAssessments() {
    try {
        const response = await fetch(`${API_BASE_URL}/assessments`, {
            headers: authHeaders()
        });

        if (response.ok) {
            const assessments = await response.json();
            const recentAssessmentsDiv = document.getElementById('recentAssessments');

            if (assessments.length === 0) {
                recentAssessmentsDiv.innerHTML = '<p class="text-muted">No assessments yet. Start by filling out the form above!</p>';
                return;
            }

            let html = '<div class="list-group">';
            assessments.slice(0, 5).forEach(assessment => {
                const riskClass = assessment.riskLevel === 'Low' ? 'list-group-item-success' :
                    assessment.riskLevel === 'Medium' ? 'list-group-item-warning' : 'list-group-item-danger';
                html += `
                    <div class="list-group-item ${riskClass}">
                        <div class="d-flex w-100 justify-content-between">
                            <h5 class="mb-1">Assessment #${assessment.id}</h5>
                            <small>${new Date(assessment.assessmentDate).toLocaleDateString()}</small>
                        </div>
                        <p class="mb-1">Risk Score: ${assessment.riskScore.toFixed(2)} (${assessment.riskLevel})</p>
                        <small>BMI: ${assessment.bmi}</small>
                    </div>`;
            });
            html += '</div>';
            recentAssessmentsDiv.innerHTML = html;
        }
    } catch (error) {
        console.error('Load assessments error:', error);
    }
}

// Update Quick Stats
async function updateQuickStats() {
    try {
        const response = await fetch(`${API_BASE_URL}/assessments`, {
            headers: authHeaders()
        });
        if (response.ok) {
            const assessments = await response.json();
            document.getElementById('totalAssessments').textContent = assessments.length;
        }
    } catch (error) {
        console.error('Update stats error:', error);
    }
}

// Reset Form
function resetForm() {
    document.getElementById('assessmentForm').reset();
    document.getElementById('bmiDisplay').style.display = 'none';
    document.getElementById('resultSection').style.display = 'none';
    currentAssessment = null;
    const saveBtn = document.getElementById('saveBtn');
    if (saveBtn) {
        saveBtn.disabled = false;
        saveBtn.innerHTML = '<i class="fas fa-save me-2"></i>Save Assessment';
        saveBtn.className = 'btn btn-success btn-lg w-100';
    }
}
