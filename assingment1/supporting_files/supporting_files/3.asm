    .data
a:
    21
b:
    16
c:
    22
    .text
main:
    load %x0, $a, %x3
    load %x0, $b, %x4
    load %x0, $c, %x5
    bgt %x3, %x4, one
    bgt %x4, %x5, two
    bgt %x5, %x3, third
    end
one:
    bgt %x3, %x5, oneo
    addi %x5, 0, %x10
    end
oneo:
    addi %x3, 0, %x10
    end
two:
    bgt %x4, %x3, twoo
    addi %x3, 0, %x10
    end
twoo:
    addi %x4, 0, %x10
    end
third:
    bgt %x5, %x4, thirdo
    addi %x4, 0, %x10
    end
thirdo:
    addi %x5, 0, %x10
    end