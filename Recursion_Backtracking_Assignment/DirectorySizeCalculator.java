import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.HashSet;
import java.util.Set;

public class DirectorySizeCalculator {
    static long recursiveSize(Path path, Set<Object> visited) throws IOException {
        BasicFileAttributes attributes = Files.readAttributes(path, BasicFileAttributes.class);
        if (!attributes.isDirectory()) return attributes.size();
        Object key = attributes.fileKey() == null ? path.toRealPath().toString() : attributes.fileKey();
        if (!visited.add(key)) return 0;
        long total = 0;
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
            for (Path child : stream) total += recursiveSize(child, visited);
        }
        return total;
    }

    static long iterativeSize(Path root) throws IOException {
        long total = 0;
        Set<Path> visited = new HashSet<>();
        java.util.ArrayDeque<Path> stack = new java.util.ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            Path path = stack.pop();
            Path real = path.toRealPath();
            if (!visited.add(real)) continue;
            if (Files.isDirectory(path)) {
                try (DirectoryStream<Path> stream = Files.newDirectoryStream(path)) {
                    for (Path child : stream) stack.push(child);
                }
            } else total += Files.size(path);
        }
        return total;
    }

    public static void main(String[] args) throws Exception {
        if (args.length == 0) {
            System.out.println("Usage: java DirectorySizeCalculator <directory-path>");
            return;
        }
        Path root = Paths.get(args[0]);
        long recursive = recursiveSize(root, new HashSet<>());
        long iterative = iterativeSize(root);
        System.out.println("Recursive size: " + recursive + " bytes");
        System.out.println("Iterative size: " + iterative + " bytes");
    }
}
