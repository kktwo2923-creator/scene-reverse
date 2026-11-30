// sub_348020 at 0x348020, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_348020()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            continue;
        } else {
            break;
        }
        break;
    }
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    x3 = 1;
    *(uint64_t*)0x6e70a0 = w3;
    *(uint64_t*)0x6e70d0 = w3;
    *(uint64_t*)0x6e70f4 = w3;
    x3 = 0x3b9aca00;
    *(uint64_t*)0x6e70fc = w3;
    x27 += 0x980;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x2 = xzr;
    while (true) {
        if (x2 >= x4) {
            break;
        } else {
            x5 = *(void*)(x3 + (x2 << 3));
            x6 = *(void*)(x5 + 0x20);
            if (w6 != 0) {
                x7 = *(void*)(x5 + 16);
                if (x7 == 0) {
                    x5 = *(void*)(x5 + 0x18);
                    if (x5 != 0) {
                        *(void*)(x5) = w6;
                    }
                } else {
                    *(void*)(x7) = w6;
                }
            }
            x2 += 1;
            continue;
        }
        break;
    }
    stack_40 = x1;
    stack_38 = x0;
    x27 += 0x70;
    x0 = *(void*)(x27)[0]; x1 = *(void*)(x27)[1];
    sub_348360(x0, x1, xzr);
    sub_348360(stack_38, stack_40, xzr);
    x27 += 0x110;
    x3 = *(void*)(x27)[0]; x4 = *(void*)(x27)[1];
    x3 |= x4;
    x4 = *(uint64_t*)0x6e7118;
    x3 = x4 | x3;
    __asm("cset x3, ne");
    *(uint64_t*)0x6e710c = w3;
    x3 = *(uint64_t*)0x6e7104;
    x4 = 0x400;
    __asm("csel x3, x4, x3, gt");
    *(uint64_t*)0x6e7104 = w3;
    x3 = *(uint64_t*)0x6e70bc;
    if (w3 > 0) {
        x0 = 1;
        *(uint64_t*)0x6e70ec = w0;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

