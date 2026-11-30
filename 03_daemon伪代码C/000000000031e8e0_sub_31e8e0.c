// sub_31e8e0 at 0x31e8e0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_31e8e0()
{
    while (true) {
        x16 = *(void*)(x28 + 16);
        if (sp <= x16 /* unsigned */) {
label_31ea40:
            sub_369b70(x0, x1, x2, x30);
            x0 = stack_8;
            continue;
        }
    }
label_31e958:
    stack_38 = x0;
    x0 += 0xa70;
    sub_30b8d0(x0, x1, x2);
    x0 = stack_20;
    x1 = *(void*)(x0);
    while (true) {
        if (x1 != 0) {
            x0 += 0xa78;
            sub_30b2c0(x0, x1);
            sub_31eb50(stack_18);
            x2 = stack_18;
            x3 = x2 + 0x18;
            x4 = *(uint64_t*)0x6e18b8;
            x5 = *(uint64_t*)0x6e1888;
            x4 -= x5;
            *(uint64_t*)0x6e18b8 = x4;
            x4 = *(uint64_t*)0x6e18a0;
            *(void*)(x2) = x4;
            *(uint64_t*)0x6e18a0 = x2;
            x1 = *(void*)(x3);
            x0 = stack_20;
            continue;
        } else {
            break;
        }
        break;
    }
    x2 = stack_38;
    *(void*)(x2 + 0x810) = xzr;
    sub_362510(x0, xzr);
    x2 = stack_38;
    *(void*)(x2 + 0x808) = xzr;
    x0 += 0xa70;
    sub_30bda0();
    x29 = stack_8;
    x30 = stack_0;
    return x0;
    stack_30 = x30;
    stack_8 = x29;
    w2 = *(uint64_t*)0x6e5600;
    if (w2 != 0) {
label_31ea2c:
        sub_365130("", 0x27);
        goto label_31ea40;
    }
    w2 = *(void*)(x0)[0]; w3 = *(void*)(x0)[1];
    if (w2 != w3) {
label_31ea1c:
        sub_365130("e wrong listruntime: unblock on closing polldescruntime: inconsistent write deadlineruntime: sudog with non-nil waitlink...", 0x24);
        goto label_31ea2c;
    }
    x2 = x0 + 0x818;
    x3 = *(void*)(x2);
    while (true) {
        if (x3 == 0) {
            break;
        } else {
            x4 = x3 + 0x20;
            x5 = x3 + 0x24;
            w4 = *(void*)(x4);
            w5 = *(void*)(x5);
            if (w5 == w4) {
                x4 = x3 + 0x18;
                x3 = *(void*)(x4);
                continue;
            } else {
                break;
            }
            break;
        }
        break;
    }
    if (x3 != 0) {
        goto label_31ea1c;
    }
    goto label_31e958;
}

