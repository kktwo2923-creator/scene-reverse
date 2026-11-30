// sub_3599c0 at 0x3599c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_3599c0()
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
    stack_50 = x30;
    stack_8 = x29;
    sub_358bc0(x0, x1, 2, 1);
    stack_40 = xzr;
    x4 = *(uint64_t*)0x6bd550;
    stack_40 = x4;
    x4 = 1;
    sub_358eb0(x0, x1, 0x1c, sp + 0x40, x4, x4);
    x4 = *(uint64_t*)0x6bd550;
    x4 += 1;
    *(uint64_t*)0x6bd550 = x4;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

