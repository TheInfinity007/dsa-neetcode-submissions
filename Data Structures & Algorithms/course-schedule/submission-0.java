
class Solution {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        Map<Integer, Course> allCourses = new HashMap<>();
        Queue<Course> activeCourses = new LinkedList<>();   // All nodes with 0 indegree

        IntStream.range(0, numCourses).forEach(i -> allCourses.put(i, new Course(i)));

        // Populate the dependencies
        for (int i = 0; i < prerequisites.length; i++) {
            int courseName1 = prerequisites[i][0];
            int courseName2 = prerequisites[i][1];

            Course mainCourse = allCourses.get(courseName1);
            Course secondCourse = allCourses.get(courseName2);

            mainCourse.dependencies.add(secondCourse);
            secondCourse.dependents.add(mainCourse);

            allCourses.put(courseName1, mainCourse);
            allCourses.put(courseName2, secondCourse);
        }

        // Iterate over allTheCourse and find the courses with 0 dependencies
        for (Map.Entry<Integer, Course> entry : allCourses.entrySet()) {
            if (entry.getValue().dependencies.isEmpty()) {
                activeCourses.add(allCourses.get(entry.getKey()));
            }
        }

        int coursesTaken = 0;
        // Process all the active courses
        while (!activeCourses.isEmpty()) {
            Course course = activeCourses.poll();
            coursesTaken++;
            course.dependents.forEach(c -> {
                c.dependencies.remove(course);
                if (c.dependencies.isEmpty()) {
                    activeCourses.add(c);
                }
            });
        }

        return coursesTaken == numCourses;
    }


    class Course {
        Set<Course> dependents = new HashSet<>();
        Set<Course> dependencies = new HashSet<>();

        int name;

        Course(int name) {
            this.name = name;
        }

        @Override
        public int hashCode() {
            return Objects.hash(this.name);
        }

        @Override
        public boolean equals(Object obj) {
            if(this == obj) {
                return true;
            }

            if(!(obj instanceof Course)){
                return false;
            }

            return ((Course)obj).name == this.name;
        }
    }
}
