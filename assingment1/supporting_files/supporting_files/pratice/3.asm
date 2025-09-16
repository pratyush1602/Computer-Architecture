    .data
a:
    5
    .text
main:
    load %x0, $a, %x3
    addi %x0, 1, %x4
    addi %x0, 1, %x5
    addi %x0, 0, %x6
loop:
    beq %x3, %x6, endl
    mul %x4, %x5, %x7
    addi %x5, 1, %x5
    add %x0, %x7, %x4
    addi %x6, 1, %x6
    jmp loop
endl:
    end