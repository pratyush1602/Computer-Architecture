    .data
a:
    9
    4
    3
    .text
main:
    load %x0, $a, %x3
    addi %x0, 1, %x9
    load %x9, $a, %x4
    addi %x9, 1, %x9
    load %x9, $a, %x5
loop:
    bgt %x3, %x4, first
    end
first:
    bgt %x3, %x5, first_f
    addi %x5, 0, %x10
    end
first_f:
    addi %x3, 0, %x10
    end