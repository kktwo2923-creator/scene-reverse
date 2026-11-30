// sub_358220 at 0x358220, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358220()
{
    while (true) {
        x16 = *(void*)(x28 + 0x18);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_36d420(x0, x1, x2, x30);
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
    stack_40 = x1;
    x3 = *(void*)(x0 + 16)[0]; x1 = *(void*)(x0 + 16)[1];
    x3 -= x1;
    sub_358180(x0, x1, x3 - 10);
    x3 = stack_40;
    x3 &= 1;
    x4 += 0xbd8;
    x3 = x4 + (x3 << 4);
    x4 = stack_38;
    *(void*)(x4) = xzr;
    x5 = *(void*)(x3);
    if (x5 == 0) {
        *(void*)(x3) = x4;
    } else {
        x0 = *(void*)(x3 + 8);
        *(void*)(x0) = x4;
    }
    *(void*)(x3 + 8) = x4;
    x0 += 0xbf8;
    w1 = *(uint64_t*)0x6bdbf8;
    __asm("ubfx x1, x1, #0x0, #0x8");
    if (w1 == 0) {
        x1 = 1;
        *(void*)(x0) = w1;
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

