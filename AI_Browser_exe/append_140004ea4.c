// append @ 140004ea4

/* Library Function - Single Match
    public: class std::basic_string<char,struct std::char_traits<char>,class std::allocator<char> >
   & __ptr64 __cdecl std::basic_string<char,struct std::char_traits<char>,class std::allocator<char>
   >::append(char const * __ptr64 const,unsigned __int64) __ptr64
   
   Library: Visual Studio 2017 Release */

basic_string<char,struct_std::char_traits<char>,class_std::allocator<char>_> * __thiscall
std::basic_string<char,std::char_traits<char>,std::allocator<char>_>::append
          (basic_string<char,std::char_traits<char>,std::allocator<char>_> *this,char *param_1,
          __uint64 param_2)

{
  longlong lVar1;
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *pbVar2;
  
  lVar1 = *(longlong *)(this + 0x10);
  if ((ulonglong)(*(longlong *)(this + 0x18) - lVar1) < param_2) {
    this = (basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
           FUN_14000269c((undefined8 *)this,param_2,0,(undefined8 *)param_1,param_2);
  }
  else {
    *(__uint64 *)(this + 0x10) = lVar1 + param_2;
    pbVar2 = this;
    if (0xf < *(ulonglong *)(this + 0x18)) {
      pbVar2 = *(basic_string<char,std::char_traits<char>,std::allocator<char>_> **)this;
    }
    FUN_140027850((undefined8 *)(pbVar2 + lVar1),(undefined8 *)param_1,param_2);
    (pbVar2 + lVar1)[param_2] = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0
    ;
  }
  return (basic_string<char,struct_std::char_traits<char>,class_std::allocator<char>_> *)this;
}

