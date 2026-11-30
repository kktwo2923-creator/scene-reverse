// sub_5c66e0 at 0x5c66e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c66e0()
{
    stack_10[0] = x20; stack_10[1] = x19;
    x19 = xzr;
    x20 += 0xf98;
    while (true) {
label_5c6714:
        w8 = *(void*)(x20 - 4);
        if (w8 > 0) {
label_5c66fc:
            sub_5c5d40(w19);
        } else {
            w8 = *(void*)(x20);
            if (w8 >= 1) {
                goto label_5c66fc;
            } else {
            }
        }
    }
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
    x19 += 1;
    x20 += 0x74;
    if (x19 != 16) {
        goto label_5c6714;
    }
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
}

