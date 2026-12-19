
# Maintenance and Sustainable Software Engineering

## 1. Software Maintenance

Software maintenance is important for the LH Medical Treatment Management System because hospital requirements, treatment procedures, billing rules and security requirements may change over time.

The system is organised into separate packages such as model, service, billing, validation and controller. This modular structure makes maintenance easier because changes to one area can be made with limited impact on other components.

### Types of Maintenance

**Corrective Maintenance:** Fixing errors discovered during operation, such as incorrect treatment cost calculations or problems when cancelling a treatment course.

**Adaptive Maintenance:** Updating the system to support changes in hospital policies, insurance requirements, Java versions or external services.

**Perfective Maintenance:** Improving existing features, such as adding better treatment reports, improving the console interface or supporting additional medical services.

**Preventive Maintenance:** Improving code quality, documentation, validation and automated testing to reduce the likelihood of future problems.

## 2. Maintainability Principles

The project applies several software engineering principles:

- **Modularity:** Classes are separated according to their responsibilities.
- **Encapsulation:** Private attributes protect important data, while public methods control access.
- **Reusability:** The abstract MedicalService class allows different medical services to implement their own fee calculations.
- **Low Coupling:** Billing operations are separated through the IBillingImplementor interface.
- **Testing:** JUnit tests help identify defects when the system is modified.
- **Documentation:** UML diagrams, OCL constraints and business rules support future developers.

The Bridge design pattern separates treatment-course concepts from billing implementation, making it easier to introduce additional billing methods.

## 3. Sustainable Software Engineering

Sustainable Software Engineering aims to reduce the environmental and resource impact of software throughout its lifecycle.

The following principles are relevant to this project:

**Resource Efficiency:** The system uses lightweight Java classes and in-memory collections for the prototype, avoiding unnecessary infrastructure requirements.

**Efficient Processing:** Treatment records are stored in collections, and calculations are performed only when required.

**Maintainable Architecture:** Modular code reduces duplicated work and makes future improvements easier, potentially reducing development and maintenance effort.

**Data Minimisation:** A real deployment should collect and retain only the patient information necessary for treatment administration and legal requirements.

**Responsible Data Management:** Patient information must be protected through access controls, encryption, secure backups and appropriate retention policies before the system is used in a real hospital.

## 4. Limitations and Future Improvements

The current implementation is an educational prototype. It stores information in memory, so records are lost when the application closes. It does not yet include a production database, user authentication, role-based access control, encryption or integration with external hospital systems.

Future versions could introduce:

- A secure database with backup and recovery.
- Role-based access for practitioners, administrators and billing staff.
- Encryption for sensitive patient information.
- Audit logs to record important changes to treatment records.
- Integration with hospital and insurance systems.
- Performance monitoring and automated deployment tests.

These improvements would make the system more secure, reliable, scalable and suitable for future development.

## 5. Conclusion

The project demonstrates maintainability through modular design, encapsulation, reusable classes, the Bridge design pattern and automated unit testing. It also considers sustainability through resource-efficient implementation, reduced duplication and maintainable architecture. Further work is required before the prototype could be considered suitable for real hospital use, particularly in security, persistence, privacy and reliability.
