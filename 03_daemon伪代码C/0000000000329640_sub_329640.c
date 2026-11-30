// sub_329640 at 0x329640, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_329640()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_40 = x30;
    stack_8 = x29;
    stack_48 = x0;
    x0 += 0xbe8;
    sub_30b8d0();
    x0 += 0x9f0;
    x0 = sub_316400();
    stack_30 = x0;
    x0 += 0xbe8;
    sub_30bda0();
    x1 = 1;
    x2 = stack_30;
    *(void*)(x2 + 16) = w1;
    x1 = *(void*)(x28 + 0x30);
    x3 = *(void*)(x1 + 0x108);
    x3 += 1;
    x1 = *(void*)(x28 + 0x30);
    stack_28 = x1;
    sub_328830(stack_48, x2, xzr, w3);
    x1 = stack_28;
    x2 = *(void*)(x1 + 0x108);
    x3 = x2 - 1;
    *(void*)(x1 + 0x108) = w3;
    if (w2 == 1) {
        w0 = *(void*)(x28 + 0xb1);
        if (((w0 >> 0) & 1) != 0) {
            x0 = -0x522;
            *(void*)(x28 + 16) = x0;
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

