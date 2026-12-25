class Directory:
    def __init__(self, father, level = -1, name = "=", size = 0):
        self.level = level
        self.name = name
        self.size = size
        self.father = father