**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Expected Result |
| --- | --- | --- |
| `PassInApplication` | Main application class | No errors during startup |
| `ExceptionEntityHandler` | Exception handling class | Correct HTTP status codes returned for each exception |
| `AttendeeController` | Attendee controller class | Correct attendee badge and check-in responses |
| `AttendeeService` | Attendee service class | Correct attendee badge and check-in logic |
| `CheckInService` | Check-in service class | Correct check-in logic |

### Automated Test Plan

#### Integration/API Checks

| Test Case | Description | Expected Result |
| --- | --- | --- |
| API endpoint `/attendees/{attendeeId}/badge` | Get attendee badge | Correct attendee badge response |
| API endpoint `/attendees/{attendeeId}/check-in` | Register check-in | Correct check-in response and updated attendee badge |

#### Regression Suite

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Attendee already exists | Attempt to register check-in for existing attendee | Conflict HTTP status code |
| Attendee not found | Attempt to get attendee badge for non-existent attendee | Not Found HTTP status code |
| Event full | Attempt to register check-in for full event | Bad Request HTTP status code |
| Event not found | Attempt to get attendee badge for non-existent event | Not Found HTTP status code |

### Manual Test Cases

| Test Case | Description | Expected Result |
| --- | --- | --- |
| User registration | Register new attendee | Correct attendee badge response |
| Check-in | Register check-in for attendee | Correct check-in response and updated attendee badge |
| Attendee badge retrieval | Get attendee badge | Correct attendee badge response |
| Event full | Attempt to register check-in for full event | Error message displayed to user |

### Version-Migration Focus

| Test Case | Description | Expected Result |
| --- | --- | --- |
| Dependency version changes | Update dependencies to latest versions | No errors during startup |
| Runtime version changes | Update runtime environment to latest version | No errors during startup |
| Database schema changes | Update database schema to latest version | Correct data retrieval and storage |
| API endpoint changes | Update API endpoints to latest version | Correct API responses |