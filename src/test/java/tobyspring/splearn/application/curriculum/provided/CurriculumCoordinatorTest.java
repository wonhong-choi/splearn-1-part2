package tobyspring.splearn.application.curriculum.provided;

import lombok.RequiredArgsConstructor;
import org.junit.jupiter.api.Test;
import tobyspring.splearn.domain.curriculum.Curriculum;
import tobyspring.splearn.support.stereotype.ApplicationServiceTest;
import tobyspring.splearn.support.test.BaseApplicationServiceTest;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ApplicationServiceTest
@RequiredArgsConstructor
class CurriculumCoordinatorTest extends BaseApplicationServiceTest {
    final CurriculumCoordinator curriculumCoordinator;

    @Test
    void create() {
        Curriculum curriculum = curriculumCoordinator.create(prepareCourse().getId());

        assertThat(curriculum.getId()).isNotNull();
    }
}