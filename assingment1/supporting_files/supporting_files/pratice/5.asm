    .data
a:
    40
    23
    50
    60
    10
b:  
    5
    .text
main:
    load %x0, $b, %x3
    addi %x0, 0, %x4
    addi %x0, 0, %x5
    addi %x0, 1, %x6
loop:
    beq %x3, %x4, endl
    beq %x3, %x6, change
    load %x5, $a, %x20
    load %x6, $a, %x21
    blt %x20, %x21, swap
    addi %x5, 1, %x5
    addi %x6, 1, %x6
    jmp loop
swap:
    store %x20, 0, %x6
    store %x21, 0, %x5
    addi %x5, 1, %x5
    addi %x6, 1, %x6
    jmp loop
change:
    addi %x4, 1, %x4
    addi %x0, 0, %x5
    addi %x0, 1, %x6
    jmp loop
endl:
    end