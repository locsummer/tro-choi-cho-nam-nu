import SwiftUI

// MARK: - 8 Game Categories
enum GameType: String, CaseIterable, Identifiable {
    case shapes = "shapes"
    case colors = "colors"
    case sizes = "sizes"
    case puzzle = "puzzle"
    case counting = "counting"
    case feedAnimal = "feed_animal"
    case vehicles = "vehicles"
    case oddOneOut = "odd_one_out"
    
    var id: String { rawValue }
    
    var title: String {
        switch self {
        case .shapes: return "Shape Sorting"
        case .colors: return "Color Matching"
        case .sizes: return "Size Ordering"
        case .puzzle: return "Animal Puzzle"
        case .counting: return "Counting"
        case .feedAnimal: return "Feed Animals"
        case .vehicles: return "Vehicles"
        case .oddOneOut: return "Odd One Out"
        }
    }
    
    var subtitle: String {
        return "12 Levels"
    }
    
    var emoji: String {
        switch self {
        case .shapes: return "🟡"
        case .colors: return "🎨"
        case .sizes: return "📏"
        case .puzzle: return "🧩"
        case .counting: return "🎈"
        case .feedAnimal: return "🍖"
        case .vehicles: return "🚗"
        case .oddOneOut: return "🔍"
        }
    }
    
    var themeColor: Color {
        switch self {
        case .shapes: return Color(red: 0.98, green: 0.44, blue: 0.52)
        case .colors: return Color(red: 0.38, green: 0.76, blue: 0.97)
        case .sizes: return Color(red: 0.52, green: 0.82, blue: 0.48)
        case .puzzle: return Color(red: 0.99, green: 0.72, blue: 0.28)
        case .counting: return Color(red: 0.72, green: 0.54, blue: 0.93)
        case .feedAnimal: return Color(red: 0.99, green: 0.85, blue: 0.35)
        case .vehicles: return Color(red: 0.40, green: 0.85, blue: 0.95)
        case .oddOneOut: return Color(red: 0.95, green: 0.45, blue: 0.72)
        }
    }
    
    var totalLevels: Int { 12 }
}

// MARK: - Shapes
enum ShapeType: String, CaseIterable, Identifiable {
    case circle = "circle"
    case square = "square"
    case triangle = "triangle"
    case star = "star"
    case heart = "heart"
    case diamond = "diamond"
    case moon = "moon"
    case cloud = "cloud"
    
    var id: String { rawValue }
    
    var name: String {
        switch self {
        case .circle: return "Circle"
        case .square: return "Square"
        case .triangle: return "Triangle"
        case .star: return "Star"
        case .heart: return "Heart"
        case .diamond: return "Diamond"
        case .moon: return "Moon"
        case .cloud: return "Cloud"
        }
    }
    
    var color: Color {
        switch self {
        case .circle: return Color(red: 0.95, green: 0.35, blue: 0.35)
        case .square: return Color(red: 0.30, green: 0.65, blue: 0.95)
        case .triangle: return Color(red: 0.40, green: 0.80, blue: 0.45)
        case .star: return Color(red: 0.98, green: 0.78, blue: 0.25)
        case .heart: return Color(red: 0.92, green: 0.42, blue: 0.65)
        case .diamond: return Color(red: 0.65, green: 0.45, blue: 0.95)
        case .moon: return Color(red: 0.98, green: 0.85, blue: 0.30)
        case .cloud: return Color(red: 0.45, green: 0.78, blue: 0.98)
        }
    }
}

struct ShapeItem: Identifiable, Equatable {
    let id: UUID = UUID()
    let type: ShapeType
    var isMatched: Bool = false
    var currentOffset: CGSize = .zero
}

// MARK: - Color Game Item
enum GameColor: String, CaseIterable, Identifiable {
    case red, blue, yellow, green, purple, orange, pink
    var id: String { rawValue }
    
    var name: String {
        switch self {
        case .red: return "Red"
        case .blue: return "Blue"
        case .yellow: return "Yellow"
        case .green: return "Green"
        case .purple: return "Purple"
        case .orange: return "Orange"
        case .pink: return "Pink"
        }
    }
    
    var color: Color {
        switch self {
        case .red: return Color(red: 0.95, green: 0.32, blue: 0.32)
        case .blue: return Color(red: 0.28, green: 0.65, blue: 0.95)
        case .yellow: return Color(red: 0.98, green: 0.82, blue: 0.22)
        case .green: return Color(red: 0.35, green: 0.80, blue: 0.42)
        case .purple: return Color(red: 0.68, green: 0.42, blue: 0.92)
        case .orange: return Color(red: 0.98, green: 0.55, blue: 0.22)
        case .pink: return Color(red: 0.95, green: 0.50, blue: 0.70)
        }
    }
}

struct ColorObjectItem: Identifiable, Equatable {
    let id: UUID = UUID()
    let color: GameColor
    let emoji: String
    var isMatched: Bool = false
    var currentOffset: CGSize = .zero
}

// MARK: - Size Item
struct SizeItem: Identifiable, Equatable {
    let id: UUID = UUID()
    let sizeRank: Int
    let emoji: String
    var isMatched: Bool = false
}

// MARK: - Animal Puzzle
struct PuzzlePiece: Identifiable, Equatable {
    let id: Int
    let name: String
    let icon: String
    var isPlaced: Bool = false
}

// MARK: - Feed Animals
struct AnimalFoodItem: Identifiable, Equatable {
    let id: Int
    let animalName: String
    let animalEmoji: String
    let foodName: String
    let foodEmoji: String
    var isFed: Bool = false
}

// MARK: - Vehicles
enum TransportType: String, CaseIterable, Identifiable {
    case land, air, water
    var id: String { rawValue }
    var name: String {
        switch self {
        case .land: return "Land"
        case .air: return "Air"
        case .water: return "Water"
        }
    }
    var emoji: String {
        switch self {
        case .land: return "🚗"
        case .air: return "✈️"
        case .water: return "🚢"
        }
    }
}

struct VehicleModel: Identifiable, Equatable {
    let id: Int
    let name: String
    let emoji: String
    let type: TransportType
    var isMatched: Bool = false
}

// MARK: - Odd One Out
struct OddItem: Identifiable, Equatable {
    let id: Int
    let emoji: String
    let isOdd: Bool
}
