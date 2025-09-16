    .data
a:
    5
    4
    7
    8
    3
    9
b:
    6
    .text
main:
    load %x0, $b, %x3
    addi %x0, 0, %x4
    addi %x0, 0, %x5
    addi %x0, 1, %x6 
loop:
    beq %x3, %x4, endl
    beq %x3, %x6, change
    load %x5, $a, %x10
    load %x6, $a, %x11
    blt %x10, %x11, swap
    addi %x5, 1, %x5
    addi %x6, 1, %x6
    jmp loop
change:
    addi %x4, 1, %x4
    addi %x0, 0, %x5
    addi %x0, 1, %x6
    jmp loop
swap:
    store %x11, 0, %x5
    store %x10, 0, %x6
    addi %x5, 1, %x5
    addi %x6, 1, %x6
    jmp loop
endl:
    end