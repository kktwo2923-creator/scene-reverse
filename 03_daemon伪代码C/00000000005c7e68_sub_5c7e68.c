// sub_5c7e68 at 0x5c7e68, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7e68()
{
    stack_10[0] = x20; stack_10[1] = x19;
    x19 = xzr;
    x20 += 0x4f0;
    while (true) {
label_5c7e9c:
        w8 = *(void*)(x20 - 4);
        if (w8 > 0) {
label_5c7e84:
            sub_5c7ec4(w19);
        } else {
            w8 = *(void*)(x20);
            if (w8 >= 1) {
                goto label_5c7e84;
            } else {
            }
        }
    }
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
    x19 += 1;
    x20 += 0x74;
    if (x19 != 16) {
        goto label_5c7e9c;
    }
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
}

