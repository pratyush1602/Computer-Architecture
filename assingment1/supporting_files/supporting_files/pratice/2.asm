    .data
a:
    3
    3
    1
    4
    4
    5
b:  
    6
    .text
main:
    load %x0, $b, %x3
    addi %x0, 0, %x4
    addi %x0, 0, %x5
    addi %x0, 1, %x6
    addi %x0, 20, %x7
    addi %x0, 0, %x15
    addi %x0, 1, %x16
    addi %x0, 1, %x23
loop:
    beq %x4, %x3, endl
    beq %x6, %x3, chain
    load %x5, $a, %x10
    load %x6, $a, %x11
    blt %x10, %x11, swap
    addi %x5, 1, %x5
    addi %x6, 1, %x6
    jmp loop
chain:
    addi %x4, 1, %x4
    addi %x0, 0, %x5
    addi %x0, 1, %x6
    jmp loop
swap:
    store %x10, 0, %x6
    store %x11, 0, %x5
    addi %x5, 1, %x5
    addi %x6, 1, %x6
    jmp loop
endl:
    beq %x15, %x3, ee
    load %x15, $a, %x21
    load %x16, $a, %x22
    beq %x21, %x22, sum
    bne %x21, %x22, storing
    jmp endl
sum:
    addi %x23, 1, %x23
    addi %x15, 1, %x15
    addi %x16, 1, %x16
    jmp endl
storing:
    store %x23, 0, %x7
    addi %x7, 1, %x7
    addi %x0, 1, %x23
    addi %x15, 1, %x15
    addi %x16, 1, %x16
    jmp endl
ee:
    addi %x0, 12, %x12
    end