# CONTEXT

As a Java web developer, you are responsible for designing and developing a **medical tele-expertise system**. This system aims to optimize the patient journey by facilitating coordination between general practitioners and specialists while ensuring efficient and timely patient care.

The system allows a general practitioner to request a specialist’s opinion for a specific patient, promoting remote medical collaboration and improved quality of care.

## Detailed Process

### 1. Patient Arrival and Registration

When a patient arrives at the hospital, a nurse performs the initial intake:

* **Administrative data entry:** identity, contact information, social security number, insurance
* **Medical data collection:** medical history, allergies, current treatments
* **Vital signs measurement:**

    * Blood pressure
    * Heart rate
    * Body temperature
    * Respiratory rate
    * Weight and height (if necessary)

### 2. Waiting Queue

Once registration is complete, the patient is automatically added to the waiting queue to consult with a general practitioner.

### 3. Consultation with the General Practitioner

The general practitioner accesses the patient's file containing all the data entered by the nurse. Then, they proceed with:

* **Clinical examination:** physical examination of the patient (touching, listening, observing, etc.)
* **Symptom analysis:** what the patient reports and describes (complaints)
* **Consultation creation:** records observations into the system

### 4. Treatment Decision

At this stage, two scenarios are possible:

**Scenario A: Direct Treatment**

If the general practitioner can handle the case (common illness, simple prescription), they:

* Establish a **diagnosis** (identified disease)
* **Prescribe a treatment:** prescribed medication (e.g., Paracetamol 1g, three times/day; Cough syrup, two spoons/day)
* **Close the consultation** (status: *COMPLETED*)

**Scenario B: Tele-Expertise Required**

If the situation requires a specialist’s opinion, the practitioner follows these steps:

**Step 1: Request Specialist Opinion**

* Clicks “Request Specialist Opinion”
* Consultation is saved with status: *PENDING_SPECIALIST_OPINION*
* Consultation remains open until a response is received

**Step 2: Identify Specialty**

* Selects the required specialty based on the patient’s case
* Examples: Cardiologist, Pulmonologist, Dermatologist, Neurologist, Endocrinologist, etc.

**Step 3: Search for Specialists**

* The system automatically displays specialists of that specialty
* Displayed information: Name, consultation fee, availability status
* Uses **Stream API**: filters by specialty and sorts by fee

**Step 4: Check Availability**

* The practitioner selects a specialist
* The system displays the specialist’s real-time schedule:

    * Available slots (future only)
    * Booked or past slots
* The practitioner selects an available slot

**Step 5: Create and Link the Request**

The practitioner fills out the request form with:

* Question to the specialist
* Links the request to the consultation (status: *PENDING_SPECIALIST_OPINION*)
* Sets the priority level (URGENT / NORMAL / NON-URGENT)
* Notifies the specialist of the new request

## Communication Between Professionals

The general practitioner contacts the specialist for expert advice regarding:

* **Diagnosis:** confirmation or guidance
* **Test interpretation:** lab or imaging results
* **Therapeutic strategy:** best treatment plan
* **Patient management:** recommendations on next steps

### Communication Modes

**Synchronous Tele-Expertise:**

* Live exchange via video or phone call
* Real-time case discussion
* Immediate specialist response

**Asynchronous Tele-Expertise:**

* The practitioner sends the patient’s file via the platform
* The specialist reviews the file
* Responds within 24–48 hours with a written opinion

# Functional Requirements

## Authentication Module

* Simple login/logout
* Three roles: *General Practitioner*, *Specialist*, and *Nurse*

## Nurse Module

**US1: Patient Admission**

**Step 1:** Search for the patient

**Step 2a:** Existing patient found

* Display information
* Enter new vital signs
* Add to waiting queue

**Step 2b:** New patient

* Name, surname, date of birth
* Social security number
* Phone, address (optional)
* Vital signs
* Create patient file
* Automatically added to the waiting queue after registration

**US2: View Registered Patients**

* Simple list of patients of the day
* Display: Name, surname, arrival time, vital signs, social security number
* Sort by arrival time (oldest to newest)
* Use **Stream API** to filter patients by registration date

## General Practitioner Module

**US1: Create a Consultation**

* Select an existing patient
* Enter the purpose and observations
* Fixed consultation fee: 150 DH

**US3: Request Expertise**

* Choose a specialty
* Use **Stream API** to filter specialists by specialty and fee
* View available time slots (fixed schedules)
* Select a time slot
* Ask the specialist a question and provide relevant data or test results

**US4: View Total Cost**

* Total = Consultation (e.g., 150 DH) + Expertise (specialist fee) + Medical procedures
* Use **Lambda expressions:** calculation with `map().sum()`

## Specialist Module

**US5: Configure Profile**

* Set consultation fee
* Define specialty
* Fixed consultation duration: 30 minutes

**US6: View Time Slots**

* Predefined 30-minute slots:

    * 09:00–09:30 ✓ Available
    * 09:30–10:00 ✓ Available
    * 10:00–10:30 ✓ Available
    * 10:30–11:00 ✗ Unavailable
    * 11:00–11:30 ✓ Available
    * 11:30–12:00 ✓ Available

System updates automatically:

* Reserved slot → becomes unavailable
* Past slot → archived automatically
* Cancellation → slot becomes available again

**US7: View Expertise Requests**

* List of received requests
* Use **Stream API** to filter by status (*PENDING*, *COMPLETED*) and priority
* View patient details and the question asked

**US8: Respond to Expertise**

* Enter medical opinion
* Enter recommendations
* Mark as *Completed*

## Medical Procedures

* X-ray
* Ultrasound
* MRI
* Electrocardiogram (records heart electrical activity)
* Dermatological procedures (Laser)
* Fundus exam (retina examination)
* Blood test
* Urine test

## Bonus

(Two possible options)

To manage staff, two approaches can be considered:

**Option 1:** Add staff directly via SQL or scripts

**Option 2:** For a full project, create an administrator role with a management interface

# Technical Requirements

* Maven
* HTTP
* Jakarta EE
* Tomcat or other (Jetty, Netty, GlassFish)
* Servlet, JSP, JSTL
* Stateful authentication (sessions)
* BCrypt (for password hashing)
* CSRF protection
* JUnit/Mockito
* JPA / Hibernate
