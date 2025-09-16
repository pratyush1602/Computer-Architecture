    .data
a:
    5
    .text
main:
    load %x0, $a, %x3
    add %x0, %x3, %x4
    addi %x0, 1, %x5
    addi %x0, 1, %x6
    addi %x0, 1, %x7
loop:
    bgt %x6, %x3, endl
    mul %x5, %x7, %x10
    add %x0, %x10, %x5
    addi %x7, 1, %x7
    addi %x6, 1, %x6
    jmp loop
endl:
    end