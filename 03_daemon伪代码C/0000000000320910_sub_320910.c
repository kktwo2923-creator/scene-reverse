// sub_320910 at 0x320910, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_320910()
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
    x27 = *(void*)(x1);
    x3 = *(void*)(x1 + 0x1250);
    if (x3 == 0) {
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        stack_40 = x1;
        sub_320ae0(x0, *(void*)(x1 + 0x1240), xzr, x3);
        x0 += 0x880;
        sub_30af20(x0, stack_20);
        w3 = *(uint64_t*)0x6e5aa0;
        if (w3 != 0) {
            x0 = stack_40;
            sub_36bbc0(x0, *(void*)(x0 + 0x1250));
            *(void*)(x25) = x1;
        } else {
            x0 = stack_40;
        }
        *(void*)(x0 + 0x1250) = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    }
}

