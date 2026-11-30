// sub_330890 at 0x330890, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_330890()
{
    stack_20 = x30;
    stack_8 = x29;
    x2 = *(void*)(x28 + 0x30);
    x2 = *(void*)(x2 + 0xd0);
    if (x2 == 0) {
        x27 = *(void*)(x0);
        x0 += 0xdb8;
        sub_30bda0();
        x29 = stack_8;
        x30 = stack_0;
        return x0;
    } else {
        x3 = 0x3564;
        x2 += x3;
        w3 = *(uint64_t*)0x6e55b0;
        if (((w3 >> 0) & 1) == 0) {
            x3 = 1;
            while (true) {
                __asm("ldaxr w4, [x2]");
                x4 += x3;
                __asm("stlxr w27, w4, [x2]");
                if (x27 == 0) break;
            }
        } else {
            x3 = 1;
            __asm("ldaddal w3, w4, [x2]");
            x4 += x3;
        }
        if (((w4 >> 0) & 1) == 0) {
            x29 = stack_8;
            x30 = stack_0;
            return x0;
        } else {
            sub_365130("bad sequence number", 0x13);
            __halt(); /* stops here */
        }
    }
}

