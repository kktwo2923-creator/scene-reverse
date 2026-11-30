// sub_355f50 at 0x355f50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_355f50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369af0(x0, x1, x2, x30);
            continue;
        } else {
            break;
        }
        break;
    }
    stack_60 = x30;
    stack_8 = x29;
    x3 = *(void*)(x26 + 8)[0]; x4 = *(void*)(x26 + 8)[1];
    stack_40 = x3;
    x3 = *(void*)(x28 + 0x30);
    x0 = *(void*)(x3 + 0xb8);
    x3 = *(void*)(x26 + 0x18);
    sub_339430(x0, 2, 0x23, x3, x4);
    sub_335ce0(stack_40);
    if (((w1 >> 0) & 1) == 0) {
        stack_2f = w2;
        stack_2e = w1;
        x3 = *(void*)(x0 + 0x98);
        x4 = stack_50;
        *(void*)(x4 + 8) = x3;
        x3 = *(void*)(x0 + 0x30);
        if (x3 != 0) {
            x3 = *(void*)(x3 + 0x40);
            *(void*)(x4 + 16) = x3;
        }
        stack_48 = x0;
        x3 = stack_30;
        x3 &= 1;
        x5 = x0 + 0x90;
        w5 = *(void*)(x5);
        x5 &= -0x1001;
        *(void*)(x4 + 0x20) = w5;
        w5 = *(void*)(x0 + 0xb0);
        *(void*)(x4 + 0x24) = w5;
        w5 = *(void*)(x0 + 0xba);
        x3 = 0x130;
        __asm("csel x3, x3, xzr, ne");
        x4 += 0xc20;
        x0 = sub_35af10(xzr, stack_40, x4 + x3, x3, x4, w5);
        x3 = stack_50;
        *(void*)(x3 + 0x18) = x0;
        x0 = stack_48;
        w1 = stack_2e;
        w2 = stack_2f;
    }
    sub_3360e0();
    sub_339050(stack_38, 4, 2);
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

