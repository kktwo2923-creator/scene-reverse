// sub_36c5d0 at 0x36c5d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36c5d0(int64_t x0)
{
    x8 = 0xac;
    __asm("svc #0x0");
    __asm("sxtw x19, w0");
    x8 = 0xb2;
    __asm("svc #0x0");
    __asm("sxtw x1, w0");
    __asm("sxtw x0, w19");
    x2 = stack_8;
    x8 = 0x83;
    __asm("svc #0x0");
    return x0;
}

