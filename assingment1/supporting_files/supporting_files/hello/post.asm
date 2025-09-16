    .data
a:
    -1
    .text
main:
    load %x0, $a, %x3
    bgt %x3, 0, success
    subi %x0, 1, %x10
    end
success:
    addi %x0, 1, %x10
    end