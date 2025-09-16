    .data
a:
    121
    .text
main:
    load %x0, $a, %x3
    load %x0, $a, %x4
    addi %x0, 0, %x5
palin:
    beq %x3, %x0, endl
    divi %x3, 10, %x3
    muli %x5, 10, %x5
    add %x5, %x31, %x5 
    jmp palin
endl:
    beq %x5, %x4, success
    subi %x0, 1, %x10
    subi %x0, 5, %x11
    end
success:
    addi %x0, 1, %x10
    addi %x0, 5, %x11
    end