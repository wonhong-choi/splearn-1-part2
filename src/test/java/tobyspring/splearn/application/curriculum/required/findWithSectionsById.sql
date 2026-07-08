select c1_0.id,
       c1_0.course_id,
       s1_0.curriculum_id,
       s1_0.section_order,
       s1_0.id,
       l1_0.section_id,
       l1_0.lesson_order,
       l1_0.id,
       l1_0.title,
       s1_0.title
from curriculum c1_0
         left join section s1_0 on c1_0.id = s1_0.curriculum_id
         left join lesson l1_0 on s1_0.id = l1_0.section_id
where c1_0.id = ?