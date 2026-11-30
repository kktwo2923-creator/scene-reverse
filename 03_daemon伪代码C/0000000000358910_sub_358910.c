// sub_358910 at 0x358910, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_358910()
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
    stack_40 = x30;
    stack_8 = x29;
    x1 = *(void*)(x26 + 8)[0]; x2 = *(void*)(x26 + 8)[1];
    stack_20 = x2;
    stack_28 = x1;
    x1 = x2 & 1;
    x0 += 0xbc0;
    sub_30b8d0(x0, x1);
    sub_358220(stack_28, stack_20);
    x0 += 0xbc0;
    sub_30bda0();
    x1 = stack_30;
    x2 += 0x398;
    *(void*)(x2 + (x1 << 3)) = xzr;
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

