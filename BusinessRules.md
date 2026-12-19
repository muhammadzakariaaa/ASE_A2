
# LH Medical Treatment Management System
## Business Rules and Constraints

### 1. Client Management
- Every treatment course must be associated with an existing registered client.
- A client must have a medical history record.
- Client information must be available before treatment begins.

### 2. Treatment Course Management
- Every treatment course must have a unique course ID.
- A treatment course must contain at least one medical service before approval.
- A course must follow the defined lifecycle:
  PLANNED → APPROVED → IN_PROGRESS → COMPLETED.
- A cancelled course can be restarted.
- A completed course cannot be cancelled or modified.

### 3. Practitioner Management
- A contact practitioner must be allocated before treatment coordination.
- Only valid practitioners can be assigned to a treatment course.

### 4. Financial Management
- Estimated and final treatment costs must not be negative.
- Clients must approve the estimate before treatment starts.
- An invoice can only be generated after treatment completion.
- Insurance coverage and applicable surcharges must be calculated according to the insurance policy.
- A restart fee may be applied when a cancelled course is restarted.

### 5. Prescription Management
- A prescription must have a valid prescription ID.
- A prescription must be associated with an existing treatment course.
- Duplicate prescription IDs are not permitted.
- Prescriptions cannot be added to cancelled courses.

### 6. Medical Safety
- Recorded allergies must be checked against relevant medication information.
- Allergy checking must not replace professional clinical judgement.

### 7. Data Constraints
- Course IDs, client IDs and invoice IDs must not be blank.
- Required objects must not be null.
- Financial values must be finite and non-negative.
- Treatment dates must be recorded when the corresponding lifecycle events occur.
