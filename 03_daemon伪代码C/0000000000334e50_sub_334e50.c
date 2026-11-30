// sub_334e50 at 0x334e50, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_334e50()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
            stack_8[0] = x0; stack_8[1] = x1;
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8[0]; x1 = stack_8[1];
            x2 = stack_18;
            continue;
        } else {
            break;
        }
        break;
    }
    stack_20 = x30;
    stack_8 = x29;
    if (x1 == 0) {
        x0 = xzr;
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = *(void*)(x0 + 0x30);
        w3 = *(void*)(x3 + 0x118);
        if (((w3 >> 0) & 1) != 0) {
            x0 = 1;
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            x0 = sub_367bd0(x1, x1, x2);
            if (x0 == 0) {
                x0 = sub_367bd0(stack_38);
                if (x0 == 0) {
                    x0 = 1;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                } else {
                    x0 = xzr;
                    x29 = stack_8;
                    x30 = stack_0;
                    return x0;
                }
            } else {
                x0 = 1;
                x29 = stack_8;
                x30 = stack_0;
                return x0;
            }
        }
    }
}

