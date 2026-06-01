```java
package rocketseat.com.passin.services;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AttendeeServiceTest {

    @Mock
    private AttendeeRepository attendeeRepository;

    @Mock
    private CheckInService checkInService;

    @InjectMocks
    private AttendeeService attendeeService;

    @BeforeEach
    void setup() {
        when(attendeeRepository.findByEventId(any())).thenReturn(List.of(new Attendee()));
        when(attendeeRepository.findById(any())).thenReturn(Optional.of(new Attendee()));
        when(checkInService.getCheckIn(any())).thenReturn(Optional.of(new CheckIn(LocalDateTime.now())));
    }

    @Test
    void getAllAttendeesFromEvent_ReturnsAttendeesList() {
        List<Attendee> attendees = attendeeService.getAllAttendeesFromEvent("eventId");
        assertThat(attendees).isNotNull();
        assertThat(attendees).isNotEmpty();
    }

    @Test
    void getAllAttendeesFromEvent_ReturnsEmptyList_WhenNoAttendeesFound() {
        when(attendeeRepository.findByEventId(any())).thenReturn(List.of());
        List<Attendee> attendees = attendeeService.getAllAttendeesFromEvent("eventId");
        assertThat(attendees).isNotNull();
        assertThat(attendees).isEmpty();
    }

    @Test
    void getEventsAttendee_ReturnsAttendeesListResponseDTO() {
        AttendeesListResponseDTO responseDTO = attendeeService.getEventsAttendee("eventId");
        assertThat(responseDTO).isNotNull();
        assertThat(responseDTO.getAttendeeDetailsList()).isNotNull();
        assertThat(responseDTO.getAttendeeDetailsList()).isNotEmpty();
    }

    @Test
    void getEventsAttendee_ReturnsEmptyListResponseDTO_WhenNoAttendeesFound() {
        when(attendeeRepository.findByEventId(any())).thenReturn(List.of());
        AttendeesListResponseDTO responseDTO = attendeeService.getEventsAttendee("eventId");
        assertThat(responseDTO).isNotNull();
        assertThat(responseDTO.getAttendeeDetailsList()).isNotNull();
        assertThat(responseDTO.getAttendeeDetailsList()).isEmpty();
    }

    @Test
    void verifyAttendeeSubscription_ThrowsAttendeeAlreadyExistException_WhenAttendeeIsRegistered() {
        when(attendeeRepository.findByEventIdAndEmail(any(), any())).thenReturn(Optional.of(new Attendee()));
        assertThatThrownBy(() -> attendeeService.verifyAttendeeSubscription("email", "eventId"))
                .isInstanceOf(AttendeeAlreadyExistException.class)
                .hasMessageContaining("Attendee is already registered");
    }

    @Test
    void verifyAttendeeSubscription_DoesNotThrowException_WhenAttendeeIsNotRegistered() {
        when(attendeeRepository.findByEventIdAndEmail(any(), any())).thenReturn(Optional.empty());
        attendeeService.verifyAttendeeSubscription("email", "eventId");
    }

    @Test
    void registerAttendee_SavesAttendee() {
        Attendee attendee = attendeeService.registerAttendee(new Attendee());
        assertThat(attendee).isNotNull();
        assertThat(attendee.getId()).isNotNull();
    }

    @Test
    void checkInAttendee_ChecksInAttendee() {
        attendeeService.checkInAttendee("attendeeId");
        verify(checkInService).registerCheckIn(any());
    }

    @Test
    void getAttendee_ThrowsAttendeeNotFoundException_WhenAttendeeIsNotFound() {
        when(attendeeRepository.findById(any())).thenReturn(Optional.empty());
        assertThatThrownBy(() -> attendeeService.getAttendee("attendeeId"))
                .isInstanceOf(AttendeeNotFoundException.class)
                .hasMessageContaining("Attendee not found with ID: attendeeId");
    }

    @Test
    void getAttendee_ReturnsAttendee_WhenAttendeeIsFound() {
        Attendee attendee = attendeeService.getAttendee("attendeeId");
        assertThat(attendee).isNotNull();
        assertThat(attendee.getId()).isNotNull();
    }

    @Test
    void getAttendeeBadge_ReturnsAttendeeBadgeResponseDTO() {
        AttendeeBadgeResponseDTO responseDTO = attendeeService.getAttendeeBadge("attendeeId", UriComponentsBuilder.newInstance());
        assertThat(responseDTO).isNotNull();
        assertThat(responseDTO.getAttendeeBadgeDTO()).isNotNull();
    }
}
```