package com.ntuyen.uicomponents

// Thông tin một thành phần UI trong danh sách
data class UIComponent(
    val id: String,
    val name: String,
    val description: String,
    val group: String
)

// Thứ tự các nhóm hiển thị trên màn danh sách
val groupOrder = listOf("Display", "Input", "Selection", "Navigation", "Content", "Layout")

val componentList = listOf(
    // Display
    UIComponent("text", "Text", "Displays text", "Display"),
    UIComponent("image", "Image", "Displays an image", "Display"),
    // Input
    UIComponent("textfield", "TextField", "Input field for text", "Input"),
    UIComponent("password", "PasswordField", "Input field for passwords", "Input"),
    UIComponent("toggle", "Toggle", "On/off switch", "Input"),
    UIComponent("slider", "Slider", "Selects a value from a range", "Input"),
    UIComponent("datepicker", "DatePicker", "Selects a date and time", "Input"),
    // Selection
    UIComponent("button", "Button", "Triggers an action when tapped", "Selection"),
    UIComponent("checkbox", "Checkbox", "Selects one or multiple options", "Selection"),
    UIComponent("radio", "RadioButton", "Selects a single option", "Selection"),
    UIComponent("picker", "Picker", "Selects a value from a list", "Selection"),
    // Navigation
    UIComponent("navview", "NavigationView", "Navigation container with title and back button", "Navigation"),
    UIComponent("tabbar", "TabBar", "Switches between main sections", "Navigation"),
    UIComponent("menu", "Menu", "Shows a menu with multiple actions", "Navigation"),
    // Content
    UIComponent("list", "List", "Displays a list of items", "Content"),
    UIComponent("card", "Card", "Container with content and style", "Content"),
    UIComponent("divider", "Divider", "Separates content into sections", "Content"),
    // Layout
    UIComponent("column", "Column", "Arranges elements vertically", "Layout"),
    UIComponent("row", "Row", "Arranges elements horizontally", "Layout")
)
