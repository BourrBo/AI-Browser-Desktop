// __acrt_initialize_fma3 @ 1400403f0

/* WARNING: Removing unreachable block (ram,0x000140040409) */
/* Library Function - Single Match
    __acrt_initialize_fma3
   
   Libraries: Visual Studio 2015 Release, Visual Studio 2017 Release, Visual Studio 2019 Release */

undefined8 __acrt_initialize_fma3(void)

{
  longlong lVar1;
  undefined8 uVar2;
  byte in_XCR0;
  
  DAT_140073fb8 = 0;
  lVar1 = cpuid_Version_info(1);
  if ((*(uint *)(lVar1 + 0xc) & 0x18001000) == 0x18001000) {
    uVar2 = xinuse(0);
    DAT_140073fb8 = (uint)((in_XCR0 & (byte)uVar2 & 6) == 6);
  }
  DAT_140073fbc = DAT_140073fb8;
  return 0;
}

